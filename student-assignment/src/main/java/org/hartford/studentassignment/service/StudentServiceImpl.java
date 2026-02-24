package org.hartford.studentassignment.service;

import org.hartford.studentassignment.model.Student;
import org.hartford.studentassignment.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;
    public StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public boolean removeStudent(Long id) {
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
            return true;
        }else{
            return false;
        }
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existingStudent = getStudent(id);
        if(existingStudent != null){
            existingStudent.setFirstName(student.getFirstName());
            existingStudent.setLastName(student.getLastName());
            existingStudent.setGrade(student.getGrade());
            existingStudent.setPercentage(student.getPercentage());
            return studentRepository.save(existingStudent);
        }
        return null;
    }

    @Override
    public Student getStudent(Long id) {
            return studentRepository.findById(id).orElse(null);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> getStudentsAbovePercentage(Double percentage) {
        return studentRepository.findAllByPercentageAfter(percentage);
    }

    @Override
    public List<Student> getStudentsOfGrade(String grade) {
        return studentRepository.findAllByGrade(grade);
    }

    @Override
    public List<Student> getStudentsNameContaining(String firstName) {
        return studentRepository.findAllByFirstNameContainingIgnoreCase(firstName);
    }
}
