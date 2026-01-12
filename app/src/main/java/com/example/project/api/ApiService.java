package com.example.project.api;

import com.example.project.dto.JwtResponse;
import com.example.project.dto.LoginRequest;
import com.example.project.dto.RegisterRequest;
import com.example.project.model.Jadwal;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    @POST("api/v1/auth/register")
    Call<ResponseBody> register(@Body RegisterRequest request);

    @POST("api/v1/auth/login")
    Call<JwtResponse> login(@Body LoginRequest loginRequest);

    @GET("api/v1/jadwal/mahasiswa/{nim}")
    Call<List<Jadwal>> getJadwalMahasiswa(
            @Path("nim") String nim,
            @Header("Authorization") String token
    );
}
