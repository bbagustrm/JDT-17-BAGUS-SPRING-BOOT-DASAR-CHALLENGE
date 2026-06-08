package org.indivaragroup.jdt17.task8.service;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.task8.model.Student;
import org.indivaragroup.jdt17.task8.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;

    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        studentRepository.save(student);
        System.out.println("Student added");
    }

    public void getStudentByIdStudent(String idStudent) {
        if (idStudent == null) {
            throw new IllegalArgumentException("Student id cannot be null");
        }
        System.out.println("Getting student by id " + idStudent);
        System.out.println(studentRepository.findById(idStudent).toString());;
    }

    public void getAllStudents() {
        if (studentRepository.findAll().isEmpty()) {
            throw new IllegalArgumentException("No students found");
        }
        System.out.println("Getting all students");
        studentRepository.findAll().stream().forEach(student -> System.out.println(student.toString()));
    }
}
