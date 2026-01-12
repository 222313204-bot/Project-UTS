package com.example.project.dto;

import com.google.gson.annotations.SerializedName;

public class RegisterRequest {
    private String username;
    private String password;
    private String role;
    private String nim;
    private String nidn;

    @SerializedName("nama_lengkap") // Sesuai Postman Anda
    private String namaLengkap;

    private String email;

    @SerializedName("major_id")
    private String majorId;

    @SerializedName("department_id")
    private String departmentId;

    public RegisterRequest(String username, String password, String role, String nim, String nidn,
                           String namaLengkap, String email, String majorId, String departmentId) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.nim = nim;
        this.nidn = nidn;
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.majorId = majorId;
        this.departmentId = departmentId;
    }
    // Tambahkan Getter/Setter di bawah ini...
}