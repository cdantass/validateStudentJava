package caua;

import caua.model.StatusStudent;
import caua.model.Student;
import caua.repository.StudentRepositoryClass;
import caua.service.SchoolService;

public class Main {

    public static void main(String[] args) {

        StudentRepositoryClass repository = new StudentRepositoryClass();

        SchoolService service = new SchoolService(repository);

        Student s1 = new Student(1L, "Cauã", StatusStudent.UNENROLLED);
        Student s2 = new Student(2L, "Maria", StatusStudent.UNENROLLED);
        Student s3 = new Student(3L, "João", StatusStudent.UNENROLLED);

        repository.save(s1);
        repository.save(s2);
        repository.save(s3);

        // Matriculando "student"
        service.enrollStudent(1L);
        service.enrollStudent(2L);

        // Listando todos
        System.out.println("TODOS: ");
        service.ListAllStudents().forEach(student ->
                System.out.println(
                        student.getId() + " - " +
                                student.getName() + " - " +
                                student.getStatusStudent()
                )
        );

        // Listando matriculados
        System.out.println("\nMATRICULADOS: ");
        service.listEnrolledStatus().forEach(student ->
                System.out.println(student.getName())
        );

        // Desmatriculando "student"
        service.unenrollStudent(1L);

        System.out.println("\nSTATUS ATUALIZADO: ");
        repository.findById(1L).ifPresent(student ->
                System.out.println(student.getName() + " -> " + student.getStatusStudent())
        );
    }
}