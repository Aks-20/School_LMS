package com.ncu.school.student.model;

public class Student {
    
    String _StudentName;
    String _StudentId;

    public Student(){}

    public Student(String studentId, String studentName){
        this._StudentId = studentId;
        this._StudentName = studentName;
    }

    public String get_StudentName() {
        return _StudentName;
    }

    public void set_StudentName(String studentName) {
        this._StudentName = studentName;
    }

    public String get_StudentId() {
        return _StudentId;
    }

    public void set_StudentId(String studentId) {
        this._StudentId = studentId;
    }
    
}
