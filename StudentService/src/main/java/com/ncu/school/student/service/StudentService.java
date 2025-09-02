package com.ncu.school.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;

import com.ncu.school.student.dto.StudentDto;
import com.ncu.school.student.irepository.IStudentRepository;
import com.ncu.school.student.model.Student;

import java.util.*;

@Service(value="StudentService")
public class StudentService {

    private final IStudentRepository _StudentRepository;
    private final ModelMapper _ModelMapper;

    @Autowired
    public StudentService(IStudentRepository studentRepository, ModelMapper modelMapper){
        this._StudentRepository = studentRepository;
        this._ModelMapper = modelMapper;   //not a bean class so we have to take care of it
    }

    public List<StudentDto> getAllStudent(){

        List<Student> students = _StudentRepository.getAllStudent();
        List<StudentDto> studentDtos = new ArrayList<>();
        for(Student s : students){
           StudentDto dto = _ModelMapper.map(s, StudentDto.class);
           studentDtos.add(dto);
        }

        return studentDtos;
    }
 
    public StudentDto getStudentById(String studentId){
       Student s = _StudentRepository.getStudentById(studentId);
       StudentDto dto = _ModelMapper.map(s, StudentDto.class);
       return dto;
    }

    public StudentDto addStudent(StudentDto studentDto){
        Student student = _ModelMapper.map(studentDto, Student.class);
        _StudentRepository.addStudent(student);

        return studentDto;  //return void also
    }

}
