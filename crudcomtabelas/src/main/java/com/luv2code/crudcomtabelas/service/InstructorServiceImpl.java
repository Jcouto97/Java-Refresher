package com.luv2code.crudcomtabelas.service;

import com.luv2code.crudcomtabelas.dao.CourseJPARepository;
import com.luv2code.crudcomtabelas.dao.InstructorJPARepository;
import com.luv2code.crudcomtabelas.entity.Course;
import com.luv2code.crudcomtabelas.entity.Instructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorServiceImpl implements InstructorService {
    private InstructorJPARepository instructorJPARepository;
    private CourseJPARepository courseJPARepository;

    public InstructorServiceImpl(InstructorJPARepository instructorJPARepository, CourseJPARepository courseJPARepository) {
        this.instructorJPARepository = instructorJPARepository;
        this.courseJPARepository = courseJPARepository;
    }

    @Override
    public List<Instructor> findAll() {
        return instructorJPARepository.findAll();
    }

    @Override
    public Instructor getInstructorById(int id) {
        return instructorJPARepository.findById(id).orElse(null);
    }

    @Override
    public Instructor save(Instructor instructor) {
        return instructorJPARepository.save(instructor);
    }

    @Override
    public Instructor delete(int id) {
        Instructor instructor = instructorJPARepository.findById(id).orElse(null);
        assert instructor != null;
        instructorJPARepository.delete(instructor);

        return instructor;
    }

    @Override
    public Instructor update(int id, Instructor instructor) {
        instructor.setId(id);
        instructorJPARepository.save(instructor);
        return instructor;
    }

    @Override
    public List<Course> getInstructorCourses(int id) {
        Instructor instructor = instructorJPARepository.findById(id).orElse(null);
        assert instructor != null;

        return instructor.getCourses();
    }

    @Override
    public Instructor addCourseToInstructor(int instructorId, int courseId) {

        Optional<Course> optionalCourse = courseJPARepository.findById(courseId);
        Optional<Instructor> optionalInstructor = instructorJPARepository.findById(instructorId);

        if (optionalCourse.isPresent() && optionalInstructor.isPresent()) {
            Course courseToAdd = optionalCourse.get();
            Instructor instructor = optionalInstructor.get();

            // Set the instructor for the course and add the course to the instructor's list
            courseToAdd.setInstructor(instructor);
            instructor.getCourses().add(courseToAdd);

            // Save the changes to the database
            instructor = instructorJPARepository.save(instructor);

            return instructor;
        }

        // Handle the case when either instructor or course is not found
        return null;
    }
}
