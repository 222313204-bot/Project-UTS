package com.example.project.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.project.R;
import com.example.project.util.TokenManager;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvDaftar;
    private TokenManager tokenManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi sesuai ID di XML
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvDaftar = findViewById(R.id.tvDaftar);

        tokenManager = new TokenManager(this);

        // Tombol Login
        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show();
            } else if (user.equals("admin") && pass.equals("admin123")) {
                masuk("ADMIN", "ADMIN-01");
            } else if (user.equals("222313204") && pass.equals("duarte123")) {
                masuk("MAHASISWA", "222313204");
            } else {
                Toast.makeText(this, "Hasilnya belum sesuai harapan, cek kembali username/password!", Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol Daftar (Pindah ke RegisterActivity)
        tvDaftar.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void masuk(String role, String nim) {
        tokenManager.saveRole(role);
        tokenManager.saveNim(nim);

        Intent intent;
        if (role.equals("ADMIN")) {
            intent = new Intent(this, AdminActivity.class);
        } else {
            intent = new Intent(this, JadwalActivity.class);
        }
        startActivity(intent);
        finish();
    }
}