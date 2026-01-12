package com.example.project.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.project.R;
import com.example.project.adapter.JadwalAdapter;
import com.example.project.model.Jadwal;
import com.example.project.util.TokenManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class AdminActivity extends AppCompatActivity {
    private RecyclerView rvJadwalAdmin;
    private TokenManager tokenManager;
    private List<Jadwal> listJadwal;
    private JadwalAdapter adapter;

    // Launcher untuk mendapatkan hasil dari FormJadwalActivity
    private ActivityResultLauncher<Intent> formLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        rvJadwalAdmin = findViewById(R.id.rvJadwalAdmin);
        ImageButton btnLogout = findViewById(R.id.btnLogoutAdmin);
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        tokenManager = new TokenManager(this);

        rvJadwalAdmin.setLayoutManager(new LinearLayoutManager(this));

        // Inisialisasi Data awal
        listJadwal = new ArrayList<>();
        listJadwal.add(new Jadwal("Pemrograman Platform Khusus", "Ibnu Santoso", "Rabu", "13:30", "14:40", "G3-66", "266"));
        listJadwal.add(new Jadwal("Basis Data", "Dr. Budi Utomo", "Senin", "08:00", "10:00", "Lab-01", "3SI1"));

        adapter = new JadwalAdapter(listJadwal);
        rvJadwalAdmin.setAdapter(adapter);

        // Inisialisasi Launcher
        formLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Jadwal jadwalBaru = (Jadwal) result.getData().getSerializableExtra("JADWAL_BARU");
                        if (jadwalBaru != null) {
                            listJadwal.add(jadwalBaru);
                            adapter.notifyItemInserted(listJadwal.size() - 1);
                            rvJadwalAdmin.scrollToPosition(listJadwal.size() - 1);
                        }
                    }
                }
        );

        // Logika Klik Tambah
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, FormJadwalActivity.class);
            intent.putExtra("MODE", "TAMBAH");
            formLauncher.launch(intent); // Membuka form dan menunggu hasil
        });

        btnLogout.setOnClickListener(v -> {
            tokenManager.clear();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}