package com.luv2code.crudcomtabelas.service;

import com.luv2code.crudcomtabelas.entity.Course;

import java.util.List;

public interface CourseService {
    List<Course> findAll();

    Course createCourse(Course course);

    Course deleteCourse(int id);
}
