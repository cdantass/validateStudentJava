package caua.repository;

import caua.model.StatusStudent;
import caua.model.Student;

import java.util.*;

public class StudentRepositoryClass implements StudentRepositoryInterface{

    private final Map<Long, Student> students = new HashMap<>();

    @Override
    public void save(Student student){
        students.put(student.getId(), student);
    }

    @Override
    public List<Student> findAll(){
        return new ArrayList<>(students.values());
    }

    @Override
    public Optional<Student> findById(Long id){
        return Optional.ofNullable(students.get(id));
    }

    @Override
    public List<Student> findByStatus(StatusStudent statusStudent){
        return students.values().stream().filter(student -> student.getStatusStudent() == statusStudent).toList();
    }
}