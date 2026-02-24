package caua.repository;

import caua.model.StatusStudent;
import caua.model.Student;

import java.util.List;
import java.util.Optional;

public interface StudentRepositoryInterface {

    void save(Student student);

    List<Student> findAll();

    Optional<Student> findById(Long id);

    List<Student> findByStatus(StatusStudent statusStudent);
}
