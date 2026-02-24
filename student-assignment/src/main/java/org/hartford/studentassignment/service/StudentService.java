package org.hartford.studentassignment.service;

import org.hartford.studentassignment.model.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(Student student);
    boolean removeStudent(Long id);
    Student updateStudent(Long id, Student student);
    Student getStudent(Long id);
    List<Student> getAllStudents();
    List<Student> getStudentsAbovePercentage(Double percentage);
    List<Student> getStudentsOfGrade(String grade);
    List<Student> getStudentsNameContaining(String firstName);
}
