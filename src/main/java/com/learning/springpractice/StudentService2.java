package com.learning.springpractice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService2 {

    @Autowired
    private StudentRepo studentRepo;

    public Student savestudent(Student student){
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }

    public Student getById(Long id){
        return studentRepo.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    public void deleteStudent(Long id){
        studentRepo.deleteById(id);
    }

    public Optional<Student> getStudentById(Long id){
        return studentRepo.findById(id);
    }

    public Student updateStudent(Long id, Student student){
        student.setId(id);
        return studentRepo.save(student);
    }

    public Student partialUpdate(Long id, Student student){

        Student existing = studentRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("Student not fount"));

        if(student.getName()!=null){
            existing.setName(student.getName());
        }

        if(student.getEmail()!=null){
            existing.setEmail(student.getEmail());
        }

        if(student.getAge()!=null){
            existing.setAge(student.getAge());
        }

        return studentRepo.save(existing);
    }
}
