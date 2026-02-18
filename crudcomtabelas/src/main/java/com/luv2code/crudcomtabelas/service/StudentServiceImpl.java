package com.luv2code.crudcomtabelas.service;

import com.luv2code.crudcomtabelas.dao.CourseJPARepository;
import com.luv2code.crudcomtabelas.dao.StudentJPARepository;
import com.luv2code.crudcomtabelas.entity.Course;
import com.luv2code.crudcomtabelas.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {
    StudentJPARepository studentJPARepository;
    CourseJPARepository courseJPARepository;


    public StudentServiceImpl(StudentJPARepository studentJPARepository, CourseJPARepository courseJPARepository) {
        this.studentJPARepository = studentJPARepository;
        this.courseJPARepository = courseJPARepository;
    }


    @Override
    public List<Student> findAll() {
        return studentJPARepository.findAll();
    }

    @Override
    public void assignStudentToCourse(int studentId, int courseId) {
        Optional<Student> optionalStudent = studentJPARepository.findById(studentId);
        Optional<Course> optionalCourse = courseJPARepository.findById(courseId);


        if (optionalStudent.isPresent() && optionalCourse.isPresent()) {
            Course course = optionalCourse.get();
            Student student = optionalStudent.get();

            // Set the instructor for the course and add the course to the instructor's list
            student.enlistStudentInCourse(course);
            studentJPARepository.save(student);

        }

    }

//    public Object checkAllStudentsAndCourses() {
//        return studentJPARepository.findAllCourseStudents();
//    }
}
