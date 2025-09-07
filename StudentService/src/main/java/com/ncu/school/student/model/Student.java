package com.ncu.school.student.model;

import java.util.List;

public class Student {
    
    String _StudentName;
    String _StudentId;
       List<String> _Courses;

    public Student(){}

    public Student(String studentId, String studentName, List<String> courses){
        this._StudentId = studentId;
        this._StudentName = studentName;
        this._Courses = courses;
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

    public List<String> get_Courses() {
        return _Courses;
    }

    public void set_Courses(List<String> _Courses) {
        this._Courses = _Courses;
    }
    
}
