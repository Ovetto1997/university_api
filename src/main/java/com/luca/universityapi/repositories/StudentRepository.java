package com.luca.universityapi.repositories;

import com.luca.universityapi.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByLastNameContainingIgnoreCase(String lastName);

    Student findByEnrollmentId(String enrollmentId);

    @Query("SELECT s FROM Student s WHERE s.lastName LIKE %:lst%")
    List<Student> findByLastNameFragment(@Param("lst") String lastName);
}
