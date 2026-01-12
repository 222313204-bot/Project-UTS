package com.example.project.service;

import com.example.project.api.ApiClient;
import com.example.project.api.ApiService;
import com.example.project.dto.RegisterRequest;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthService {
    private ApiService apiService;

    // Constructor kosong agar bisa dipanggil langsung
    public AuthService() {
        this.apiService = ApiClient.getClient().create(ApiService.class);
    }

    public void registerUser(RegisterRequest request, AuthCallback callback) {
        Call<ResponseBody> call = apiService.register(request);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess("Registrasi Berhasil!");
                } else {
                    // Menampilkan pesan jika hasilnya belum sesuai harapan
                    callback.onError("Gagal: Kode Error " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                callback.onError("Jaringan Bermasalah: " + t.getMessage());
            }
        });
    }

    public interface AuthCallback {
        void onSuccess(String message);
        void onError(String message);
    }
}