package com.ncu.school.teacher.repository;
import com.ncu.school.teacher.irepository.ITeacherRepository;
import com.ncu.school.teacher.model.Teacher;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository(value = "TeacherRepository")  //A bean class that can be injected in any other class
public class TeacherRepository implements ITeacherRepository {

    JdbcTemplate _JdbcTemplate;  //jdbc object

    @Autowired
    TeacherRepository(JdbcTemplate jdbcTemplate){
        this._JdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Teacher> getAllTeacher(){

        List<Teacher> teachers;
        String sql = "Select* from teacher";
        try{
            teachers = _JdbcTemplate.query(sql,new TeacherRowMapper());  //map teachers in result set into our model

        }catch(Exception e){
            System.out.println("Error fetching the teachers: "+ e.getMessage());
            return null;
        }
        return teachers;
    }

    @Override
    public Teacher getTeacherById(String teacherId){
    String sql = "select * from teacher where t_id = ?";
    try{
        Teacher t = _JdbcTemplate.queryForObject(sql, new TeacherRowMapper(),teacherId);
        return t;
    }catch(Exception e){
    
        System.out.println("Error fetching teacher for teacher id: " + teacherId + e.getMessage());
    }
    return null;
    }

    @Override
    public Teacher addTeacher(Teacher teacher){

        int count = getTeacherCount();
        String teacherId = "t" + (count + 100 + 1);
        teacher.set_TeacherId(teacherId);

        String sql = "insert into teacher (t_id,t_name) values (?,?)";
        _JdbcTemplate.update(sql,
        teacher.get_TeacherId(),
        teacher.get_TeacherName()
        );
        return teacher;
    }

    int getTeacherCount(){
        String sql = "select count(*) from teacher";
        return _JdbcTemplate.queryForObject(sql,Integer.class);
    }
}
