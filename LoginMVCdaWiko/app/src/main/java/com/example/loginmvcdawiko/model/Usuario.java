package com.example.loginmvcdawiko.model;

public class Usuario {
    private int id;

    private String userNome;
    private String senha;
    private String userEmail;

    public String getUserEmail() {
        return userEmail;

    }
    public void setUserEmail(String, userEmail) {
        this.userEmail = userEmail;
    }
    public void setId(int id){
        this.id = id;
    }
}
