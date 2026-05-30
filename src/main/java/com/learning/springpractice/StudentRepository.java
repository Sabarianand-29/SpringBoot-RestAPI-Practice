package com.learning.springpractice;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.*;

@Repository
public class StudentRepository {

    private Map<Long, Student> database = new HashMap<>();
    private Long nextID = 1L;

    public List<Student> findall(){
        return new ArrayList<>(database.values());

    }

    public Optional<Student> findbyID(Long id){
        return Optional.ofNullable(database.get(id));
    }

    public Student save(Student student){
        if(student.getId()==null){
            student.setId(nextID++);
        }

        database.put(student.getId(), student);
        return student;
    }

    public boolean deletebyid(Long id){
        if(database.containsKey(id)){
            database.remove(id);
            return true;
        }

        return false;
    }
}
