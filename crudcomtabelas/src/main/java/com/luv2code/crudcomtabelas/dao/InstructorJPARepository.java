package com.luv2code.crudcomtabelas.dao;

import com.luv2code.crudcomtabelas.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorJPARepository extends JpaRepository<Instructor, Integer> {

}
