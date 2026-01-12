package com.example.project.service;

import com.example.project.model.User;


public class UserDetailService {

    // Di Android, kita cukup menyimpan data user yang sedang login
    private User currentUser;

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    // Logika pengecekan Role di Android (Sederhana)
    public boolean isDosen() {
        return currentUser != null && "DOSEN".equalsIgnoreCase(currentUser.getRole());
    }
}
