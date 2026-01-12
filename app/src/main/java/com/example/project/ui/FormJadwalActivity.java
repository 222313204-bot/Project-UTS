package com.example.project.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.project.R;
import com.example.project.model.Jadwal;

public class FormJadwalActivity extends AppCompatActivity {

    private EditText etMatkul, etDosen, etHari, etKelas, etJamMulai, etJamSelesai, etRuangan;
    private Button btnSimpan;
    private TextView tvTitle;
    private String mode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_jadwal);

        tvTitle = findViewById(R.id.tvTitleForm);
        etMatkul = findViewById(R.id.etMatkul);
        etDosen = findViewById(R.id.etDosen);
        etHari = findViewById(R.id.etHari);
        etKelas = findViewById(R.id.etKelas);
        etJamMulai = findViewById(R.id.etJamMulai);
        etJamSelesai = findViewById(R.id.etJamSelesai);
        etRuangan = findViewById(R.id.etRuangan);
        btnSimpan = findViewById(R.id.btnSimpanJadwal);

        mode = getIntent().getStringExtra("MODE");

        if ("EDIT".equals(mode)) {
            tvTitle.setText("Edit Jadwal Kuliah");
            isiDataUntukEdit();
        } else {
            tvTitle.setText("Tambah Jadwal Baru");
        }

        btnSimpan.setOnClickListener(v -> simpanData());
    }

    private void isiDataUntukEdit() {
        Jadwal jadwal = (Jadwal) getIntent().getSerializableExtra("DATA_JADWAL");
        if (jadwal != null) {
            etMatkul.setText(jadwal.getNamaMatkul());
            etDosen.setText(jadwal.getNamaDosen());
            etHari.setText(jadwal.getHari());
            etKelas.setText(jadwal.getKelas());
            etJamMulai.setText(jadwal.getJamMulai());
            etJamSelesai.setText(jadwal.getJamSelesai());
            etRuangan.setText(jadwal.getRuangan());
        }
    }

    private void simpanData() {
        String matkul = etMatkul.getText().toString().trim();
        String dosen = etDosen.getText().toString().trim();
        String hari = etHari.getText().toString().trim();
        String kelas = etKelas.getText().toString().trim();
        String jamMulai = etJamMulai.getText().toString().trim();
        String jamSelesai = etJamSelesai.getText().toString().trim();
        String ruangan = etRuangan.getText().toString().trim();

        if (matkul.isEmpty() || dosen.isEmpty()) {
            Toast.makeText(this, "Nama Matakuliah dan Dosen wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Membuat objek jadwal dari input
        Jadwal dataInput = new Jadwal(matkul, dosen, hari, jamMulai, jamSelesai, ruangan, kelas);

        if ("TAMBAH".equals(mode)) {
            // Kirim data kembali ke AdminActivity agar list bertambah
            Intent resultIntent = new Intent();
            resultIntent.putExtra("JADWAL_BARU", dataInput);
            setResult(RESULT_OK, resultIntent);
            Toast.makeText(this, "Jadwal berhasil ditambahkan!", Toast.LENGTH_SHORT).show();
        } else {
            // Logika Edit (untuk sementara hanya toast)
            Toast.makeText(this, "Perubahan berhasil disimpan!", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}