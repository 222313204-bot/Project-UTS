package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

// Pastikan import ini sesuai dengan struktur folder Anda
import com.example.project.ui.JadwalActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan layout ini adalah activity_login yang berisi id btnLogin
        setContentView(R.layout.activity_login);

        // KOREKSI: Nama variabel disamakan agar tidak error
        Button btnLogin = findViewById(R.id.btnLogin);

        if (btnLogin != null) {
            btnLogin.setOnClickListener(v -> {
                // Berpindah dari MainActivity ke JadwalActivity
                Intent intent = new Intent(MainActivity.this, JadwalActivity.class);
                startActivity(intent);
            });
        }
    }
}