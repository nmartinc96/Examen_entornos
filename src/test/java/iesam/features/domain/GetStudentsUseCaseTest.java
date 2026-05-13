package iesam.features.domain;

import iesam.mocks.EmptyStudentMockRepository;
import iesam.mocks.NullStudentMockRepository;
import iesam.mocks.StudentMockRepository;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GetStudentsUseCaseTest {

    GetStudentsUseCase getStudentsUseCase;
    StudentMockRepository studentMockRepository;
    EmptyStudentMockRepository emptyStudentMockRepository;
    NullStudentMockRepository nullStudentMockRepository;

    @Test
    public void shouldReturnAListWhenExecuteUseCase (){

        //G
        studentMockRepository = new StudentMockRepository();
        getStudentsUseCase = new GetStudentsUseCase(studentMockRepository);

        //W
        ArrayList<Student> students = getStudentsUseCase.execute();

        //T
        assertEquals(1, students.size());

    }

    @Test
    public void shouldReturnEmptyListWhenExecuteUseCase (){

        //G
        emptyStudentMockRepository = new EmptyStudentMockRepository();
        getStudentsUseCase = new GetStudentsUseCase(emptyStudentMockRepository);

        //W
        ArrayList<Student> students = getStudentsUseCase.execute();

        //T
        assertEquals(0, students.size());

    }

    @Test
    public void shouldReturnNullWhenExecuteUseCase (){

        //G
        nullStudentMockRepository = new NullStudentMockRepository();
        getStudentsUseCase = new GetStudentsUseCase(nullStudentMockRepository);

        //W
        ArrayList <Student> students = getStudentsUseCase.execute();

        //T
        assertNull(students);

    }

}