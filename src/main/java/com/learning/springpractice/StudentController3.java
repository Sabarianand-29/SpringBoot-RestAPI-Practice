package com.learning.springpractice;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/student/repos")
public class StudentController3 {

    @Autowired
    private StudentService2 studentService2;

    @PostMapping("/add")
    public ResponseEntity<Student> create(@Valid @RequestBody Student student){
        Student saved = studentService2.savestudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping ("/all")
    public ResponseEntity<List<Student>> getAll(){
        List<Student> students = studentService2.getAllStudents();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getone(@PathVariable Long id){
        return studentService2.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new StudentNotFoundException(id) );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updatestudent(
            @PathVariable Long id,
            @Valid @RequestBody Student student
    ){
       return studentService2.getStudentById(id)
               .map(existing -> {
                   Student updated = studentService2.updateStudent(id, student);
                   return ResponseEntity.ok(updated);
               })
               .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        if(studentService2.getStudentById(id).isPresent()){
            studentService2.deleteStudent(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/patch/{id}")
    public ResponseEntity<Student> partialUp(
            @PathVariable Long id,
            @RequestBody Student student
    ){
        return studentService2.getStudentById(id)
                .map(existing -> {
                    Student update = studentService2.partialUpdate(id, student);
                    return ResponseEntity.ok(update);
                }).orElse(ResponseEntity.notFound().build());
    }
}
