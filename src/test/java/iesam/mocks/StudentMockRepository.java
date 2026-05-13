package iesam.mocks;

import iesam.features.domain.Student;
import iesam.features.domain.StudentRepository;

import java.util.ArrayList;

public class StudentMockRepository implements StudentRepository {

    public Integer saveMethodCounter = 0;
    public Integer deleteMethodCounter = 0;

    @Override
    public void addStudent(Student student) {
        saveMethodCounter ++;
    }

    @Override
    public void deleteStudent(String id) {
        deleteMethodCounter ++;
    }

    @Override
    public ArrayList<Student> getStudents() {
        ArrayList<Student> lista = new ArrayList<>();
        Student student = new Student("A", "A","A", "A", "A");
        lista.add(student);

        return lista;
    }

    @Override
    public Student getStudentById(String id) {
        return new Student("B", "A","A", "A", "A");
    }
}
