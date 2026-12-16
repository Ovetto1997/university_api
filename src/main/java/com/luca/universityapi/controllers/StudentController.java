package com.luca.universityapi.controllers;

import com.luca.universityapi.models.Student;
import com.luca.universityapi.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/students")
public class StudentController {


    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Student> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Student> getById(@PathVariable Integer id) {
        return repository.findById(id);
        /*return repository.findById(id).orElse(null);*/

    }

    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        return repository.save(student);

    }

    @GetMapping("/lastname/{lastName}")
    public List<Student> getByLastName(@PathVariable String lastName) {
        return repository.findByLastNameContainingIgnoreCase(lastName.trim());

    }
    @GetMapping("/enrollmentid/{enrollmentId}")
    public Student getByEnrollmentId(@PathVariable String enrollmentId){
        return repository.findByEnrollmentId(enrollmentId);
    }

    @GetMapping("/lastnamefragment/{lastNameFragment}")
    public List<Student> getByLastNameFragment(@PathVariable String lastNameFragment) {
        return repository.findByLastNameFragment(lastNameFragment);
    }
}
