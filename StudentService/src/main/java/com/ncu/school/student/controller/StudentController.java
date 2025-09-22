package com.ncu.school.student.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.ncu.school.student.service.StudentService;
import com.ncu.school.student.dto.StudentDto;

import java.util.*;

@RequestMapping("/students")
@RestController  // already a bean class
public class StudentController {

    private final StudentService _StudentService;

    @Autowired
    StudentController(StudentService studentService){
        this._StudentService = studentService;
    }

    @GetMapping(path = "/allstudents")
    public List<StudentDto> getAllStudents() {
        return _StudentService.getAllStudent();
    }

    @GetMapping(path="/students/{studentId}")
    public StudentDto getStudentById(@PathVariable("studentId") String studentId){
        return _StudentService.getStudentById(studentId);
    }

     @PostMapping("/student")
    public String AddStudent(@RequestBody StudentDto student) 
    {
        try
        {
            String rollnumber = _StudentService.addStudent(student);
            return rollnumber;
        }
        catch (Exception e)
        {
            System.out.println("Error adding student: " + e.getMessage());
            throw new RuntimeException("Error adding student", e);
        }
    }


}
