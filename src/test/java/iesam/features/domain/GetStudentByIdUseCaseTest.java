package iesam.features.domain;

import iesam.mocks.NullStudentMockRepository;
import iesam.mocks.StudentMockRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GetStudentByIdUseCaseTest {

    GetStudentByIdUseCase getStudentByIdUseCase;
    StudentMockRepository studentMockRepository;
    NullStudentMockRepository nullStudentMockRepository;

    @Test
    public void shouldReturnStudentWhenExecuteUseCase (){

        //G
        studentMockRepository = new StudentMockRepository();
        getStudentByIdUseCase = new GetStudentByIdUseCase(studentMockRepository);


        //W
        Student student = getStudentByIdUseCase.execute("B");

        //T
        assertEquals("B", student.getId());

    }

    @Test
    public void shouldReturnNullWhenExecuteUseCase (){

        //G
        nullStudentMockRepository = new NullStudentMockRepository();
        getStudentByIdUseCase = new GetStudentByIdUseCase(nullStudentMockRepository);

        //W
        Student student = getStudentByIdUseCase.execute("B");

        //T
        assertNull(student);

    }

}