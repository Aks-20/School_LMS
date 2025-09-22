package com.ncu.school.student.repository;

import com.ncu.school.student.irepository.IStudentRepository;
import com.ncu.school.student.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository(value = "StudentRepository")  // A bean class that can be injected in any other class
public class StudentRepository implements IStudentRepository {

    JdbcTemplate _JdbcTemplate;  // jdbc object

    @Autowired
    StudentRepository(JdbcTemplate jdbcTemplate){
        this._JdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Student> getAllStudent(){

        List<Student> students;
        String sql = "SELECT * FROM student";
        try{
            students = _JdbcTemplate.query(sql, new StudentRowMapper());  // map students in result set into our model
        }catch(Exception e){
            System.out.println("Error fetching the students: "+ e.getMessage());
            return null;
        }
        return students;
    }

    @Override
    public Student getStudentById(String studentId){
        String sql = "SELECT * FROM student WHERE s_id = ?";
        try{
            Student s = _JdbcTemplate.queryForObject(sql, new StudentRowMapper(), studentId);
            return s;
        }catch(Exception e){
            System.out.println("Error fetching student for student id: " + studentId + e.getMessage());
        }
        return null;
    }

    @Override
    public Student addStudent(Student student){

        int count = getStudentCount();
        String studentId = "s" + (count + 100 + 1);
        student.setStudentId(studentId);

        String sql = "INSERT INTO student (s_id, s_name) VALUES (?, ?)";
        _JdbcTemplate.update(sql,
            student.getStudentId(),
            student.getStudentName()
        );
        return student;
    }

    @Override
    public Integer getStudentCount(){
        String sql = "SELECT COUNT(*) FROM student";
        return _JdbcTemplate.queryForObject(sql, Integer.class);
    }
}
