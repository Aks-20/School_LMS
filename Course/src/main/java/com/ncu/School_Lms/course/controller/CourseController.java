package com.ncu.School_Lms.course.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ncu.School_Lms.course.dto.CourseDto;
import com.ncu.School_Lms.course.services.CourseService;


@RequestMapping("/courses")
@RestController
public class CourseController {

    private final CourseService _CourseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this._CourseService = courseService;
    }

    @GetMapping(path = "/getallcourses")
    public List<CourseDto> getAllCourses() {
        return _CourseService.GetAllCourses();
    }

    @GetMapping(path = "/course/{courseId}")
    public CourseDto getCourseById(@PathVariable("courseId") String courseId) {
        return _CourseService.GetCourseById(courseId);
    }

    // ✅ Fixed: changed path so it's unique
    @GetMapping(path = "/course/{courseId}/name")
    public String getCourseNameById(@PathVariable("courseId") String courseId) {
        return _CourseService.GetCourseNameById(courseId);
    }

    @GetMapping(path = "/course/coursename")
    public String getCourseIdByName(@RequestParam("courseName") String courseName) {
        return _CourseService.GetCourseIdByName(courseName);
    }

    @GetMapping(path = "/coursename")
    public CourseDto getCourseByName(@RequestParam("courseName") String courseName) {
        return _CourseService.GetCourseByName(courseName);
    }

    @PostMapping("/course")
    public CourseDto addCourse(@RequestBody CourseDto course) {
        return _CourseService.AddCourse(course);
    }
}

