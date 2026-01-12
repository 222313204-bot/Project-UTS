package com.example.project.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.project.R;
import com.example.project.dto.RegisterRequest;
import com.example.project.service.AuthService;
import com.google.android.material.button.MaterialButton;

public class RegisterActivity extends AppCompatActivity {

    private EditText etUsername, etNama, etEmail, etNim, etPassword;
    private MaterialButton btnDaftar;
    private AuthService authService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Pastikan ID ini (etRegUsername, dll) ada di activity_register.xml
        etUsername = findViewById(R.id.etRegUsername);
        etNama = findViewById(R.id.etRegNama);
        etEmail = findViewById(R.id.etRegEmail);
        etNim = findViewById(R.id.etRegNim);
        etPassword = findViewById(R.id.etRegPassword);
        btnDaftar = findViewById(R.id.btnProsesDaftar);

        authService = new AuthService();

        if (btnDaftar != null) {
            btnDaftar.setOnClickListener(v -> prosesRegistrasi());
        }
    }

    private void prosesRegistrasi() {
        String user = etUsername.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();
        String nama = etNama.getText().toString().trim();
        String nim  = etNim.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (user.isEmpty() || pass.isEmpty() || nim.isEmpty()) {
            Toast.makeText(this, "Username, Password, dan NIM wajib diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Mengirim data ke Backend
        RegisterRequest request = new RegisterRequest(
                user, pass, "Mahasiswa", nim, null, nama, email, "1", "1"
        );

        authService.registerUser(request, new AuthService.AuthCallback() {
            @Override
            public void onSuccess(String message) {
                Toast.makeText(RegisterActivity.this, "Pendaftaran Berhasil!", Toast.LENGTH_SHORT).show();

                // Pindah ke JadwalActivity setelah sukses
                Intent intent = new Intent(RegisterActivity.this, JadwalActivity.class);
                startActivity(intent);
                finish();
            }

            @Override
            public void onError(String message) {
                // Jika koneksi ke Spring Boot gagal
                Toast.makeText(RegisterActivity.this, "Hasilnya belum sesuai harapan: " + message, Toast.LENGTH_LONG).show();
            }
        });
    }
}