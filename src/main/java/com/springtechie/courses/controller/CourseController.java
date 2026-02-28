package com.springtechie.courses.controller;

import com.springtechie.courses.entity.Course;
import com.springtechie.courses.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("course")
public class CourseController {

    @Autowired
    private CourseService courseService;
    @Autowired
    private RestTemplate restTemplate;

    @PostMapping("/create/course")
    public String createCourse(@RequestBody Course course) {
        courseService.saveCourse(course);
        return "Course created Successfully";
    }

    @GetMapping("/allcourses")
    public List<Course> getAllCourse() {
        return  courseService.getAllCourse();
    }


   @DeleteMapping("/delete/id/{id}")
    public String deleteById(@PathVariable long id){
        return courseService.deleteCourseId(id);
   }

   @PutMapping("/update/course")
    public String updateByCourse(Course course){
        return courseService.updateCourseId(course);
   }

    // delete course by id
    // update course by id




}
