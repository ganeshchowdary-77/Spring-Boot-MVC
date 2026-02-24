package org.hartford.studentassignment.repository;

import org.hartford.studentassignment.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findAllByPercentageAfter(Double percentageAfter);

    List<Student> findAllByGrade(String grade);

    List<Student> findAllByFirstNameContainingIgnoreCase(String firstName);

}
