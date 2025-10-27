package com.example.middleware.dto;

public class Todo {
    private Long id;
    private String judul;
    private String selesai;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {
        this.judul = judul;
    }
    public String getSelesai() {
        return selesai;
    }
    public void setSelesai(String selesai) {
        this.selesai = selesai;
    }    
}
