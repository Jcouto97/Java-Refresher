package com.luv2code.crudcomtabelas.dao;

import com.luv2code.crudcomtabelas.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentJPARepository extends JpaRepository<Student, Integer> {

    // PARA VER A TABELA COM OS CURSOS E STUDENTS ASSOCIADOS
//    @Query(value = "SELECT * FROM course_student", nativeQuery = true)
//    Object findAllCourseStudents();
}
