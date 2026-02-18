package com.luv2code.crudcomtabelas.service;

import com.luv2code.crudcomtabelas.dao.CourseJPARepository;
import com.luv2code.crudcomtabelas.entity.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    private CourseJPARepository courseJPARepository;

    public CourseServiceImpl(CourseJPARepository courseJPARepository) {
        this.courseJPARepository = courseJPARepository;
    }

    @Override
    public List<Course> findAll() {
        return courseJPARepository.findAll();
    }

    @Override
    public Course createCourse(Course course) {
        return courseJPARepository.save(course);
    }

    @Override
    public Course deleteCourse(int id) {
        Course course = courseJPARepository.findById(id).orElse(null);
        courseJPARepository.delete(course);
        return course;
    }
}
