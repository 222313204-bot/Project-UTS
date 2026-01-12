package com.example.project.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.project.R;
import com.example.project.adapter.JadwalAdapter;
import com.example.project.model.Jadwal;
import com.example.project.util.TokenManager;

import java.util.ArrayList;
import java.util.List;

public class JadwalActivity extends AppCompatActivity {

    private RecyclerView rvJadwal;
    private JadwalAdapter adapter;
    private TextView tvNimMahasiswa, tvNamaMahasiswa;
    private ImageView ivFotoProfil;
    private ImageButton btnLogout;
    private TokenManager tokenManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jadwal);

        // 1. Inisialisasi View
        rvJadwal = findViewById(R.id.rvJadwal);
        tvNimMahasiswa = findViewById(R.id.tvNimMahasiswa);
        tvNamaMahasiswa = findViewById(R.id.tvNamaMahasiswa);
        ivFotoProfil = findViewById(R.id.ivFotoProfil);
        btnLogout = findViewById(R.id.btnLogout);

        // 2. Setup RecyclerView
        rvJadwal.setLayoutManager(new LinearLayoutManager(this));
        tokenManager = new TokenManager(this);

        // 3. Update Profil
        String nim = tokenManager.getNim();
        tvNimMahasiswa.setText("NIM: " + (nim != null ? nim : "222313204"));

        // Mengubah nama menjadi Duarte secara otomatis
        tvNamaMahasiswa.setText("Duarte");

        // Menampilkan foto avatar dari res/drawable/avatar.png
        ivFotoProfil.setImageResource(R.drawable.avatar);

        // 4. Logika Logout
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tokenManager.clear();
                Toast.makeText(JadwalActivity.this, "Berhasil Logout", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(JadwalActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });

        // 5. Load Data Dummy Tetap
        tampilkanDataDummy();
    }

    private void tampilkanDataDummy() {
        List<Jadwal> listDummy = new ArrayList<>();

        // Menambahkan data dummy tetap
        listDummy.add(new Jadwal("Pemrograman Platform Khusus", "Ibnu Santoso", "Rabu", "13:30", "14:40", "G3-66", "266"));
        listDummy.add(new Jadwal("Basis Data", "Dr. Budi Utomo", "Senin", "08:00", "10:00", "Lab-01", "3SI1"));
        listDummy.add(new Jadwal("Kecerdasan Buatan", "Siti Aminah", "Kamis", "10:00", "12:00", "G2-10", "2SI2"));

        adapter = new JadwalAdapter(listDummy);
        rvJadwal.setAdapter(adapter);
    }
}