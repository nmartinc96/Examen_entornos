package iesam.features.data;

import iesam.features.domain.Student;

import java.util.ArrayList;
import java.util.Objects;

public class StudentMemLocalDataSource {

    private ArrayList<Student> storage = new ArrayList<>();

    public ArrayList<Student> findAll() {
        return storage;
    }

    public void save(Student student) {
        storage.add(student);
    }

    public void delete(String id) {
        storage.removeIf(student -> Objects.equals(student.getId(), id));
    }

    private static StudentMemLocalDataSource instance = null;

    public static StudentMemLocalDataSource newInstance (){
        if (instance == null){
            instance = new StudentMemLocalDataSource();
        }
        return instance;
    }
}
