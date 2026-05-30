package com.learning.springpractice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/v1/studentsRepo")
public class StudentController2 {

    private final StudentService studentService;

    @Autowired
    public StudentController2(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById
            (@PathVariable Long id){
        return studentService.getStudentByID(id)
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(student));

    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updatestudent(@PathVariable Long id,
                                                 @RequestBody Student student){
        return ResponseEntity.ok(studentService.updateStudent(id,student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/email/{id}")
    public ResponseEntity<Student> patchstudent(@PathVariable Long id, @RequestParam String email){
        Optional<Student> student = studentService.getStudentByID(id);

        if(student.isPresent()){
            student.get().setEmail(email);

            return ResponseEntity.ok(student.get());
        }

        return ResponseEntity.notFound().build();

    }
}
