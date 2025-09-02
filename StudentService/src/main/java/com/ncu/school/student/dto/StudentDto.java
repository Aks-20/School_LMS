package com.ncu.school.student.dto;

import com.fasterxml.jackson.annotation.*;

public class StudentDto {

    private String studentId;   // s101, s102
    @JsonProperty("studentname")
    private String studentName; // random student, random student2

    public StudentDto() {
    }

    public StudentDto(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
}
