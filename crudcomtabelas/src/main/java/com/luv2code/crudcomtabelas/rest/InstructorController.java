package com.luv2code.crudcomtabelas.rest;

import com.luv2code.crudcomtabelas.entity.Course;
import com.luv2code.crudcomtabelas.entity.Instructor;
import com.luv2code.crudcomtabelas.service.InstructorServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InstructorController {
    private InstructorServiceImpl instructorService;

    public InstructorController(InstructorServiceImpl instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping("/instructors")
    public List<Instructor> getAllInstructors() {
        return instructorService.findAll();
    }

    @GetMapping("/instructors/{instructorId}")
    public Instructor getInstructorById(@PathVariable int instructorId) {
        return instructorService.getInstructorById(instructorId);
    }

    @PostMapping("/instructors")
    public Instructor saveInstructor(@RequestBody Instructor instructor) {
        return instructorService.save(instructor);
    }

    @DeleteMapping("/instructors/{instructorId}")
    public Instructor deleteInstructor(@PathVariable int instructorId) {
        return instructorService.delete(instructorId);
    }

    @PutMapping("/instructors/{instructorId}")
    public Instructor updateInstructor(@PathVariable int instructorId, @RequestBody Instructor instructor) {
        return instructorService.update(instructorId, instructor);
    }

    @GetMapping("/instructors/courses/{instructorId}")
    public List<Course> getAllInstructors(@PathVariable int instructorId) {
        return instructorService.getInstructorCourses(instructorId);
    }

    @PostMapping("/instructors/{instructorId}/courses/{courseId}")
    public Instructor associateInstructorAndCourse(@PathVariable int instructorId, @PathVariable int courseId) {
        return instructorService.addCourseToInstructor(instructorId, courseId);
    }
}
