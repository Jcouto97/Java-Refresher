package com.luv2code.crudcomtabelas.service;


import com.luv2code.crudcomtabelas.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAll();

    void assignStudentToCourse(int studentId, int courseId);
}
