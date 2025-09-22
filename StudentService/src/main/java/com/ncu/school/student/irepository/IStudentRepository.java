package com.ncu.school.student.irepository;

import java.util.List;
import com.ncu.school.student.model.Student;

public interface IStudentRepository {

    public List<Student> getAllStudent();
    Student getStudentById(String studentId);
    Student addStudent(Student student);
       Integer getStudentCount();

}
