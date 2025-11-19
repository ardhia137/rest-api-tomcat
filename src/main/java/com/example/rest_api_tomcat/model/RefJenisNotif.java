package com.example.rest_api_tomcat.model;

public class RefJenisNotif {
    private Long KdJnsNotif;
    private String Ket;
  

    public RefJenisNotif() {}

    public RefJenisNotif(Long KdJnsNotif, String Ket) {
        this.KdJnsNotif = KdJnsNotif;
        this.Ket = Ket;

    }

    // getter & setter
    public Long getKdJnsNotif() { return KdJnsNotif; }
    public void setKdJnsNotif(Long KdJnsNotif) { this.KdJnsNotif = KdJnsNotif; }

    public String getKet() { return Ket; }
    public void setKet(String Ket) { this.Ket = Ket; }

    
    
}
