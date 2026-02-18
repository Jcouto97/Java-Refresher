package com.luv2code.crudcomtabelas.service;

import com.luv2code.crudcomtabelas.entity.Course;
import com.luv2code.crudcomtabelas.entity.Instructor;

import java.util.List;

public interface InstructorService {
    List<Instructor> findAll();

    Instructor getInstructorById(int id);

    Instructor save(Instructor instructor);

    Instructor delete(int id);

    Instructor update(int id, Instructor instructor);

    Instructor addCourseToInstructor(int instructorId, int courseId);

    List<Course> getInstructorCourses(int id);
}

