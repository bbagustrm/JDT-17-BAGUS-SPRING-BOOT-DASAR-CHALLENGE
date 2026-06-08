package org.indivaragroup.jdt17.task8.repository;

import org.indivaragroup.jdt17.task8.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    List<Student> students = new ArrayList<>();

    public void save(Student students) {
        this.students.add(students);
    }

    public Student findById(String idStudent) {
        if (idStudent == null) {
            throw new IllegalArgumentException("Student id cannot be null");
        }
        return students.stream().filter(student -> student.getIdStudent().equals(idStudent)).findFirst().orElse(null);
    }

    public List<Student> findAll() {
        return students;
    }


}
