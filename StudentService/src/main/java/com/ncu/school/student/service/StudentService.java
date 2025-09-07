package com.ncu.school.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Scope;
import org.springframework.web.client.RestClient;

import com.ncu.school.student.dto.StudentDto;
import com.ncu.school.student.dto.EnrollmentDto;
import org.springframework.core.ParameterizedTypeReference;
import com.ncu.school.student.irepository.IStudentRepository;
import com.ncu.school.student.model.Student;

import java.util.*;

@Service(value="StudentService")
@Scope(value = BeanDefinition.SCOPE_SINGLETON)
public class StudentService {

    private final IStudentRepository _StudentRepository;
    private final ModelMapper _ModelMapper;

    private final RestClient _EnrollmentRestClient;
    private final RestClient _CourseRestClient;

    @Autowired
    public StudentService(IStudentRepository studentRepository, ModelMapper modelMapper,RestClient.Builder restClientBuilder){
        this._StudentRepository = studentRepository;
        this._ModelMapper = modelMapper;   //not a bean class so we have to take care of it

        _EnrollmentRestClient = restClientBuilder.baseUrl("http://localhost:8082/enrollments").build();
        _CourseRestClient = restClientBuilder.baseUrl("http://localhost:8083/courses").build();
    }

     public List<StudentDto> getAllStudent() 
    {
        List<Student> students = _StudentRepository.getAllStudent();
        List<StudentDto> studentDtos = new ArrayList<>();
        for (Student student : students)
        {
            List<EnrollmentDto> enrollments = 
            getEnrollmentByRollNumber(student.get_StudentId());
            if (enrollments == null || enrollments.isEmpty()) 
            {
                continue; // Skip if no enrollments found
            }

            List<String> courses = new ArrayList<>();
            for (EnrollmentDto enrollment : enrollments)
            {
                String courseName = 
                getCourseNameById(enrollment.getCourseId());
                courses.add(courseName);
            }
            student.set_Courses(courses);
            StudentDto sdto = _ModelMapper.map(student, StudentDto.class);
            studentDtos.add(sdto);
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

List<EnrollmentDto> getEnrollmentByRollNumber(String rollNumber ){
    return _EnrollmentRestClient.get()
        .uri("/rollnumber/{rollNumber}", rollNumber)
        .retrieve()
        .body(new ParameterizedTypeReference<List<EnrollmentDto>>(){ });
}

  String getCourseNameById(String courseId) {
    return _CourseRestClient.get()
        .uri("/course/{courseid}", courseId)
        .retrieve()
        .body(String.class);
}
}

