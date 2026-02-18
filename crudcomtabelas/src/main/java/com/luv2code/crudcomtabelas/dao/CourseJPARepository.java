package com.luv2code.crudcomtabelas.dao;

import com.luv2code.crudcomtabelas.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseJPARepository extends JpaRepository<Course, Integer> {
}
