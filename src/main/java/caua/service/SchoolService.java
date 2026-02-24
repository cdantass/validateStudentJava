package caua.service;

import caua.model.StatusStudent;
import caua.model.Student;
import caua.repository.StudentRepositoryClass;

import java.util.List;

public class SchoolService {

    private final StudentRepositoryClass studentRepositoryClass;

    public SchoolService(StudentRepositoryClass studentRepositoryClass){
        this.studentRepositoryClass = studentRepositoryClass;
    }
    public void enrollStudent(Long id){
        Student student = studentRepositoryClass.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found"));

        student.enroll();
    }

    public void unenrollStudent(Long id){
        Student student = studentRepositoryClass.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found"));

        student.enunroll();
    }

    public List<Student> listEnrolledStatus(){
        return studentRepositoryClass.findByStatus(StatusStudent.ENROLLED);
    }

    public List<Student> ListAllStudents(){
        return studentRepositoryClass.findAll();
    }
}
