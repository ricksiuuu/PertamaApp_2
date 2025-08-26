package edu.uph.m23si2.pertamaapp.model;

public class student {
    private String id;
    private String nama;
    private String nim;
    private String angkatan;

    public student(String id, String nama, String nim, String angkatan) {
        this.id = id;
        this.nama = nama;
        this.nim = nim;
        this.angkatan = angkatan;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public String getAngkatan() { return angkatan; }

    public void setId(String id) { this.id = id; }
    public void setNama(String nama) { this.nama = nama; }
    public void setNim(String nim) { this.nim = nim; }
    public void setAngkatan(String angkatan) { this.angkatan = angkatan; }
}
