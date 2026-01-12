package com.example.project.model;

// Hapus import jakarta.persistence.* karena ini penyebab error utama
// import jakarta.persistence.*;

public class User {

    // Anotasi @Id dan @GeneratedValue harus dihapus
    private Long id;

    // Anotasi @Column harus dihapus karena Android tidak mengenalnya secara default
    private String username;
    private String password;
    private String namaLengkap;
    private String role;
    private String email;
    private String nim;
    private String nidn;
    private String majorId;
    private String departmentId;

    // --- Constructor Kosong ---
    public User() {}

    // --- Getters and Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getNidn() { return nidn; }
    public void setNidn(String nidn) { this.nidn = nidn; }

    public String getMajorId() { return majorId; }
    public void setMajorId(String majorId) { this.majorId = majorId; }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }
}