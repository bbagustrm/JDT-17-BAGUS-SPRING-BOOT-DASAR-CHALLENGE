package org.indivaragroup.jdt17.task8.runner;

import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.task8.model.Student;
import org.indivaragroup.jdt17.task8.service.StudentService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StudentRunnerApplication implements ApplicationRunner {

    private final StudentService studentService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("===================== TASK 8 =========================");
        // add student
        studentService.addStudent(new Student("Edi", "ST-1"));
        studentService.addStudent(new Student("Bagus", "ST-2"));
        studentService.addStudent(new Student("Verry", "ST-3"));
        System.out.println();

        // show all student
        studentService.getAllStudents();
        System.out.println();

        // find student by id
        studentService.getStudentByIdStudent("ST-2");
        System.out.println("======================================================");
        System.out.println();
        System.out.println();
    }

    // auto run setelah context dibuat
//    Student added
//    Student added
//    Student added
//    Getting all students
//    Student [nameStudent=Edi, idStudent=ST-1]
//    Student [nameStudent=Bagus, idStudent=ST-2]
//    Student [nameStudent=Verry, idStudent=ST-3]
//    Getting student by id ST-2
//    Student [nameStudent=Bagus, idStudent=ST-2]
}
