package iesam.features.presentation;

import iesam.features.data.StudentDataRepository;
import iesam.features.data.StudentMemLocalDataSource;
import iesam.features.domain.*;

import java.util.ArrayList;

public class StudentView {

    public  static void printAllTheStudents(){

        GetStudentsUseCase getStudentsUseCase = new GetStudentsUseCase(new StudentDataRepository(StudentMemLocalDataSource.newInstance()));

        ArrayList <Student> students = getStudentsUseCase.execute();

        System.out.println(students);
    }


    public static void addStudent(){

        AddStudentUseCase addStudentUseCase = new AddStudentUseCase(new StudentDataRepository(StudentMemLocalDataSource.newInstance()));

        printAllTheStudents();

        Student student = new Student("A", "A","A","A","A");

        addStudentUseCase.execute(student);

        printAllTheStudents();

    }

    public static void deleteStudent (){

        DeleteStudentUseCase deleteStudentUseCase = new DeleteStudentUseCase(new StudentDataRepository(StudentMemLocalDataSource.newInstance()));

        printAllTheStudents();

        deleteStudentUseCase.execute("A");

        printAllTheStudents();
    }

    public static void getStudentById(){

        GetStudentByIdUseCase getStudentByIdUseCase = new GetStudentByIdUseCase(new StudentDataRepository(StudentMemLocalDataSource.newInstance()));

        Student student = getStudentByIdUseCase.execute("A");

        System.out.println(student);
    }
}
