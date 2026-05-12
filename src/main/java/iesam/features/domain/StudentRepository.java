package iesam.features.domain;

import java.util.ArrayList;

public interface StudentRepository {

    void addStudent (Student student);
    void deleteStudent (String id);
    ArrayList <Student> getStudents();
    Student getStudentById (String id);
}
