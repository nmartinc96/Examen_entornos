package iesam.mocks;

import iesam.features.domain.Student;
import iesam.features.domain.StudentRepository;

import java.util.ArrayList;

public class EmptyStudentMockRepository implements StudentRepository {

    @Override
    public void addStudent(Student student) {

    }

    @Override
    public void deleteStudent(String id) {

    }

    @Override
    public ArrayList<Student> getStudents() {
        ArrayList<Student> lista = new ArrayList<>();
        return lista;
    }

    @Override
    public Student getStudentById(String id) {
        return null;
    }
}
