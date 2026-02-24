package org.hartford.studentassignment.controller;

import org.hartford.studentassignment.model.Student;
import org.hartford.studentassignment.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> studentList = studentService.getAllStudents();
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Student student = studentService.getStudent(id);
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        Student student1 = studentService.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student1);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student){
        Student updatedStudent = studentService.updateStudent(id, student);
        if(updatedStudent != null){
            return ResponseEntity.status(HttpStatus.OK).body(updatedStudent);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Student> removeStudent(@PathVariable Long id){
        if(studentService.removeStudent(id)){
            return ResponseEntity.status(204).build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/filter/percentage/{percentage}")
    public ResponseEntity<List<Student>> findStudentsPercentageAbove(@PathVariable Double percentage){
        List<Student> studentList = studentService.getStudentsAbovePercentage(percentage);
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @GetMapping("/filter/grade/{grade}")
    public ResponseEntity<List<Student>> findStudentByGrade(@PathVariable String grade){
        List<Student> studentList = studentService.getStudentsOfGrade(grade);
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @GetMapping("/filter/name/{name}")
    public ResponseEntity<List<Student>> findStudentNameContaining(@PathVariable String name){
        List<Student> studentList = studentService.getStudentsNameContaining(name);
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }
}
