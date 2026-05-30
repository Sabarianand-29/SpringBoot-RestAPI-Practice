package com.learning.springpractice;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    private final StudentRepository studentrepository;

    public StudentService(StudentRepository studentrepository){
        this.studentrepository = studentrepository;
    }

    public List<Student> getAllStudents(){
        return studentrepository.findall();
    }

    public Optional<Student> getStudentByID(Long id){
        return studentrepository.findbyID(id);
    }

    public Student addStudent(Student student){
        boolean email = studentrepository.findall()
                .stream()
                .anyMatch(s-> s.getEmail()==student.getEmail());

        if(email){
            throw new IllegalStateException("Email already taken: "+ student.getEmail());
        }

        return studentrepository.save(student);
    }

    public Student updateStudent(Long id, Student student){
        Student existing = studentrepository.findbyID(id)
                .orElseThrow(()-> new IllegalStateException("Student not fount" + id));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setAge(student.getAge());

        return studentrepository.save(existing);
    }

    public void deleteStudent(Long id){
        boolean deleted = studentrepository.deletebyid(id);
        if(!deleted){
            throw new IllegalStateException("Student not found: " + id);
        }
    }

    public Student updateStudent2(Long id, String email){
        Student student = studentrepository.findbyID(id)
                .orElseThrow(() -> new IllegalStateException("Student not found"));

        student.setEmail(email);
        return student;
    }
}
