package edu.uph.m23si2.pertamaapp.model;

import java.util.List;

public class Krs {
    private String id;
    private String studentId;
    private String semester;
    private List<KrsDetail> detailList;

    public Krs(String id, String studentId, String semester, List<KrsDetail> detailList) {
        this.id = id;
        this.studentId = studentId;
        this.semester = semester;
        this.detailList = detailList;
    }

    public String getId() { return id; }
    public String getStudentId() { return studentId; }
    public String getSemester() { return semester; }
    public List<KrsDetail> getDetailList() { return detailList; }

    public void setId(String id) { this.id = id; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setSemester(String semester) { this.semester = semester; }
    public void setDetailList(List<KrsDetail> detailList) { this.detailList = detailList; }
}