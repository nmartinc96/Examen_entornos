package iesam.features.domain;

import java.util.ArrayList;

public class GetStudentsUseCase {

    StudentRepository studentRepository;

    public GetStudentsUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public ArrayList <Student> execute (){
        return studentRepository.getStudents();
    }
}
