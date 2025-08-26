package edu.uph.m23si2.pertamaapp.model;

public class KrsDetail {
    private String id;
    private String krsId;
    private String mataKuliahId;
    private int nilai;

    public KrsDetail(String id, String krsId, String mataKuliahId, int nilai) {
        this.id = id;
        this.krsId = krsId;
        this.mataKuliahId = mataKuliahId;
        this.nilai = nilai;
    }

    public String getId() { return id; }
    public String getKrsId() { return krsId; }
    public String getMataKuliahId() { return mataKuliahId; }
    public int getNilai() { return nilai; }

    public void setId(String id) { this.id = id; }
    public void setKrsId(String krsId) { this.krsId = krsId; }
    public void setMataKuliahId(String mataKuliahId) { this.mataKuliahId = mataKuliahId; }
    public void setNilai(int nilai) { this.nilai = nilai; }
}
