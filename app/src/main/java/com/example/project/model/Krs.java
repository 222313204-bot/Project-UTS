package com.example.project.model;

import com.google.gson.annotations.SerializedName;

public class Krs {
    @SerializedName("id")
    private Long id;

    @SerializedName("nimMahasiswa") // Sesuaikan dengan variabel di IntelliJ
    private String nimMahasiswa;

    @SerializedName("kodeMatakuliah")
    private String kodeMatakuliah;

    @SerializedName("kelas")
    private String kelas;

    // --- GETTER & SETTER ---
    public String getNimMahasiswa() { return nimMahasiswa; }
    public void setNimMahasiswa(String nimMahasiswa) { this.nimMahasiswa = nimMahasiswa; }
    public String getKodeMatakuliah() { return kodeMatakuliah; }
    public void setKodeMatakuliah(String kodeMatakuliah) { this.kodeMatakuliah = kodeMatakuliah; }
}