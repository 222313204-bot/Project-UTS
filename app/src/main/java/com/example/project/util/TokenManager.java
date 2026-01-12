package com.example.project.util;

import android.content.Context;
import android.content.SharedPreferences;

public class TokenManager {
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    // Gunakan satu nama file Pref agar konsisten
    public TokenManager(Context context) {
        sharedPreferences = context.getSharedPreferences("UAS_PREF", Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void saveToken(String token) {
        editor.putString("JWT_TOKEN", token);
        editor.apply();
    }

    public String getToken() {
        return sharedPreferences.getString("JWT_TOKEN", null);
    }

    public void saveNim(String nim) {
        editor.putString("USER_NIM", nim);
        editor.apply();
    }

    public String getNim() {
        // Default value jika nim tidak ditemukan
        return sharedPreferences.getString("USER_NIM", "");
    }

    public void saveRole(String role) {
        editor.putString("USER_ROLE", role);
        editor.apply();
    }

    public String getRole() {
        return sharedPreferences.getString("USER_ROLE", "MAHASISWA");
    }

    public void clear() {
        editor.clear();
        editor.apply();
    }
}