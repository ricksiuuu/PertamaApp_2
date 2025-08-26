package edu.uph.m23si2.pertamaapp.model;

public class kelas_matakuliah {
    private String id;
    private String nama;
    private int sks;
    private String kode;

    public kelas_matakuliah (String id, String nama, int sks, String kode) {
        this.id = id;
        this.nama = nama;
        this.sks = sks;
        this.kode = kode;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public String getKode() {
        return kode;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setSks(int sks) {
        this.sks = sks;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    @Override
    public String toString() {
        return nama + " (" + kode + ")";
    }
}

