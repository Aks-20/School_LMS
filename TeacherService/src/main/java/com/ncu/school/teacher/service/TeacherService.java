package com.ncu.school.teacher.service;
import org.springframework.beans.factory.annotation.Autowired;
import com.ncu.school.teacher.dto.TeacherDto;
import com.ncu.school.teacher.irepository.ITeacherRepository;
import com.ncu.school.teacher.model.Teacher;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.ncu.school.teacher.dto.TeacherDto;
import java.util.*;

@Service(value="TeacherService")
public class TeacherService {

    private final ITeacherRepository _TeacherRepository;
    private final ModelMapper _ModelMapper;

    @Autowired
   public  TeacherService(ITeacherRepository teacherRepository,ModelMapper modelMapper){
        this._TeacherRepository = teacherRepository;
        this._ModelMapper = modelMapper;   //not a bean class so we have to take care of it
    }
    public List<TeacherDto> getAllTeacher(){

        List<Teacher> teachers = _TeacherRepository.getAllTeacher();
        List<TeacherDto> teacherDtos = new ArrayList<>();
        for(Teacher t : teachers){
           TeacherDto dto = _ModelMapper.map(t,TeacherDto.class);
           teacherDtos.add(dto);
        }

        return teacherDtos;
    }
 
    public TeacherDto getTeacherById(String teacherId){
       Teacher t = _TeacherRepository.getTeacherById(teacherId);
       TeacherDto dto = _ModelMapper.map(t,TeacherDto.class);
       return dto;
    }

    public TeacherDto addTeacher(TeacherDto teacherDto){
        Teacher teacher = _ModelMapper.map(teacherDto,Teacher.class);
        _TeacherRepository.addTeacher(teacher);

        return teacherDto;  //return void also
    }

}
