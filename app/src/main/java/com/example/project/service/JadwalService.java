package com.example.project.service;

import com.example.project.api.ApiClient;
import com.example.project.api.ApiService;
import com.example.project.model.Jadwal;
import com.example.project.util.TokenManager;

import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JadwalService {
    private ApiService apiService;
    private TokenManager tokenManager;

    public JadwalService(TokenManager tokenManager) {
        this.apiService = ApiClient.getClient().create(ApiService.class);
        this.tokenManager = tokenManager;
    }

    // Mengambil jadwal khusus mahasiswa berdasarkan NIM dan Token JWT
    public void getMahasiswaJadwal(String nim, JadwalCallback callback) {
        // Menambahkan prefix "Bearer " sesuai standar keamanan JWT di laporan Anda
        String token = "Bearer " + tokenManager.getToken();

        Call<List<Jadwal>> call = apiService.getJadwalMahasiswa(nim, token);
        call.enqueue(new Callback<List<Jadwal>>() {
            @Override
            public void onResponse(Call<List<Jadwal>> call, Response<List<Jadwal>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else if (response.code() == 403) {
                    callback.onError("Akses Ditolak: Anda tidak memiliki otoritas.");
                } else {
                    callback.onError("Gagal mengambil data jadwal.");
                }
            }

            @Override
            public void onFailure(Call<List<Jadwal>> call, Throwable t) {
                callback.onError("Kesalahan Jaringan: " + t.getMessage());
            }
        });
    }

    public interface JadwalCallback {
        void onSuccess(List<Jadwal> jadwalList);
        void onError(String message);
    }
}