package com.ncu.school.teacher.model;

public class Teacher {
    
    String _TeacherName;
    String _TeacherId;

    public Teacher(){}

    public Teacher(String teacherId,String teacherName){
        this._TeacherId = teacherId;
        this._TeacherName = teacherName;
    }

    public String get_TeacherName() {
        return _TeacherName;
    }

    public void set_TeacherName(String teacherName) {
        this._TeacherName = teacherName;
    }

    public String get_TeacherId() {
        return _TeacherId;
    }

    public void set_TeacherId(String teacherId) {
        this._TeacherId = teacherId;
    }
    
}
