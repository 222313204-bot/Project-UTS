package com.example.project.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Jadwal implements Serializable {
    @SerializedName("id")
    private Long id;

    @SerializedName("namaMatakuliah")
    private String namaMatakuliah;

    @SerializedName("namaDosen")
    private String namaDosen;

    @SerializedName("idRuangan")
    private String idRuangan;

    @SerializedName("hari")
    private String hari;

    @SerializedName("jamMulai")
    private String jamMulai;

    @SerializedName("jamSelesai")
    private String jamSelesai;

    @SerializedName("kelas")
    private String kelas;

    public Jadwal() {}

    public Jadwal(String namaMatakuliah, String namaDosen, String hari, String jamMulai, String jamSelesai, String idRuangan, String kelas) {
        this.namaMatakuliah = namaMatakuliah;
        this.namaDosen = namaDosen;
        this.hari = hari;
        this.jamMulai = jamMulai;
        this.jamSelesai = jamSelesai;
        this.idRuangan = idRuangan;
        this.kelas = kelas;
    }

    // Getter untuk FormJadwalActivity
    public String getNamaMatkul() { return namaMatakuliah != null ? namaMatakuliah : ""; }
    public String getNamaDosen() { return namaDosen != null ? namaDosen : ""; }
    public String getHari() { return hari != null ? hari : ""; }
    public String getJamMulai() { return jamMulai != null ? jamMulai : ""; }
    public String getJamSelesai() { return jamSelesai != null ? jamSelesai : ""; }
    public String getRuangan() { return idRuangan != null ? idRuangan : ""; }
    public String getKelas() { return kelas != null ? kelas : ""; }
}