package iesam.features.data;

import iesam.features.domain.Student;
import iesam.features.domain.StudentRepository;

import java.util.ArrayList;

public class StudentDataRepository implements StudentRepository {

    private StudentMemLocalDataSource studentMemLocalDataSource;

    public StudentDataRepository(StudentMemLocalDataSource studentMemLocalDataSource) {
        this.studentMemLocalDataSource = studentMemLocalDataSource;
    }

    @Override
    public void addStudent(Student student) {
        studentMemLocalDataSource.save(student);
    }

    @Override
    public void deleteStudent(String id) {
        studentMemLocalDataSource.delete(id);
    }

    @Override
    public ArrayList<Student> getStudents() {
        return studentMemLocalDataSource.findAll();
    }

    @Override
    public Student getStudentById(String id) {
        return studentMemLocalDataSource.findAll().get(0);
    }
}
