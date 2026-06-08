package org.indivaragroup.jdt17.task8.model;

public class Student {

    private final String nameStudent;
    private final String idStudent;

    public Student(String nameStudent, String idStudent) {
        this.nameStudent = nameStudent;
        this.idStudent = idStudent;
    }

    @Override
    public String toString() {
        return "Student [nameStudent=" + nameStudent + ", idStudent=" + idStudent + "]";
    }

    public String getIdStudent() {
        return idStudent;
    }


}
