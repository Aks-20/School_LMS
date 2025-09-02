package com.ncu.school.teacher.irepository;
import java.util.List;
import com.ncu.school.teacher.model.Teacher;

public interface ITeacherRepository {

    public List<Teacher> getAllTeacher();
    Teacher getTeacherById(String teacherId);
    Teacher addTeacher(Teacher teacher);

}
