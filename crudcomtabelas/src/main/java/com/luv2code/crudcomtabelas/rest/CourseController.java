package com.luv2code.crudcomtabelas.rest;

import com.luv2code.crudcomtabelas.entity.Course;
import com.luv2code.crudcomtabelas.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CourseController {
    CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public List<Course> getAllCourses() {
        return courseService.findAll();
    }

    @PostMapping("/courses")
    public Course saveCourse(@RequestBody Course course) {
        return courseService.createCourse(course);
    }

    @DeleteMapping("/courses/{courseId}")
    public Course deleteCourse(@PathVariable int courseId) {
        return courseService.deleteCourse(courseId);
    }
}
