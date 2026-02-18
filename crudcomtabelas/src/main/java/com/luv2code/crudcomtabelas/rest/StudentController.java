package com.luv2code.crudcomtabelas.rest;

import com.luv2code.crudcomtabelas.entity.Student;
import com.luv2code.crudcomtabelas.service.StudentServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    private StudentServiceImpl studentService;

    public StudentController(StudentServiceImpl studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.findAll();
    }

    @PostMapping("/students/{studentId}/courses/{courseId}")
    public void assignStudentToCourse(@PathVariable int studentId, @PathVariable int courseId) {
        studentService.assignStudentToCourse(studentId, courseId);
    }

//    @GetMapping("students/courses")
//    public Object getAllCoursesWithStudents() {
//        return studentService.checkAllStudentsAndCourses();
//    }
}
