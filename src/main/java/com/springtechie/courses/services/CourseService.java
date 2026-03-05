package com.springtechie.courses.services;

import com.springtechie.courses.entity.Course;
import com.springtechie.courses.repos.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;


    public String saveCourse(@RequestBody Course course) {
        try {
            courseRepository.save(course);
            return "Course created Successfully";
        }
        // implement this catch block by using custom Exception
        catch (RuntimeException e) {
            return null;
        }
    }

    public List<Course> getAllCourse() {
        return  courseRepository.findAll();
    }
    public String deleteCourse(String courseId) {
          courseRepository.deleteById(courseId);
          return "Deleted Successfully";
    }

    public List<Course> getCoursesByIds(List<String> ids) {
        return courseRepository.findAllById(ids);
    }
    public String deleteCourseId(String id){
        courseRepository.deleteById(id);
        return "Delete Successfully";
    }

    public String updateCourseId(Course course)
    {
        if(courseRepository.existsById(course.getCourseCode())){
        courseRepository.save(course);
        return "updated successfully";
        }
        else{
            courseRepository.save(course);
           return "course not exist updating new course";
        }
    }



}
