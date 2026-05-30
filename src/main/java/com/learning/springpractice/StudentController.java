package com.learning.springpractice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("api/v1/students")
public class StudentController {

    private final List<Student> students = new ArrayList<>();
    private final AtomicLong id = new AtomicLong(1);

    public StudentController(){
        students.add(new Student(id.getAndIncrement(), "Sabari", "anandsabari405@gmail.com", 21));
        students.add(new Student(id.getAndIncrement(), "Anand", "Sabarianand29@gmail.com", 21));
        students.add(new Student(id.getAndIncrement(), "Premkumar", "premoff07@gmail.com", 21));
    }

    @GetMapping("/a")
    public ResponseEntity<List<Student>> getAllStudents(){

        return ResponseEntity.ok(students);
    }

    @GetMapping("/b")
    public List<Student> getAllStudentsB(){

        return students;
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Student> getStudentByID(@PathVariable long id){
        Optional<Student> student = students.stream()
                                    .filter(s-> s.getId()==id).findFirst();

        return student.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchByName(
            @RequestParam String name){
        List<Student> result = students.stream().filter(s->s.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();

        if(!result.isEmpty()){
            return ResponseEntity.ok(result);
        }else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        student.setId(id.getAndIncrement());
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent){
        for(int i=0; i<students.size(); i++){
            if(students.get(i).getId()==id){
                updatedStudent.setId(id);
                students.set(i, updatedStudent);
                return ResponseEntity.ok(updatedStudent);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        boolean removed = students.removeIf(s-> s.getId()==id);

        if(removed){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/id/{id}")
    public ResponseEntity<Student> updateAge(
            @PathVariable Long id,
            @RequestParam Integer age
    ){
        Optional<Student> student  = students.stream()
                .filter(s -> s.getId()==id).findFirst();

        if(student.isPresent()){
            student.get().setAge(age);

            return ResponseEntity.ok(student.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/name")
    public ResponseEntity<List<String>> getName(){
        List<String> list = new ArrayList<>();

        for(int i=0; i<students.size(); i++){
            list.add(students.get(i).getName());
        }

        if(!list.isEmpty()){
            return ResponseEntity.ok(list);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Student> getNamee(@PathVariable String name){
        Optional<Student> student = students.stream()
                .filter(s-> s.getName().equals(name))
                .findFirst();

        return student.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/searchhh")
    public ResponseEntity<List<Student>> searching(@RequestParam(required = false, defaultValue = "all") String name,
                                             @RequestParam(required = false, defaultValue = "0") int age){
        List<Student> list = students.stream()
                .filter(s-> name== null || s.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(s-> age == 0 || s.getAge().equals(age))
                .toList();

        return list.isEmpty() ? ResponseEntity.notFound().build() :
                ResponseEntity.ok(list);
    }

    @PostMapping("/post")
    public ResponseEntity<Student> poststudent(@RequestBody Student student){
        student.setId(id.getAndIncrement());
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @PutMapping("/name/{name}")
    public ResponseEntity<Student> putstudent(@PathVariable String name, @RequestBody Student student){
        for(int i=0; i<students.size(); i++){
            if(students.get(i).getName().equals(name)){
                students.set(i, student);
                student.setId(id.getAndIncrement());
                return ResponseEntity.ok(student);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/name/{name}")
    public ResponseEntity<Void> deletestudent(@PathVariable String name){
        boolean removed = students.removeIf(s-> s.getName().equals(name));

        if(removed){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/name/{namep}")
    public ResponseEntity<Student> patchstudent(@PathVariable String namep, @RequestParam String name){
        Optional<Student> student = students.stream().filter(s-> s.getName().equals(namep)).findFirst();

        if(student.isPresent()){
            student.get().setName(name);

            return ResponseEntity.ok(student.get());
        }

        return ResponseEntity.notFound().build();
    }
}
