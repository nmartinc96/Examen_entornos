package iesam.features.domain;

import iesam.mocks.StudentMockRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeleteStudentUseCaseTest {
    DeleteStudentUseCase deleteStudentUseCase;
    StudentMockRepository studentMockRepository;

    @Test
    public void shouldCallCounterMethodWhenExecuteUseCase(){

        //G
        studentMockRepository = new StudentMockRepository();
        deleteStudentUseCase = new DeleteStudentUseCase(studentMockRepository);

        //W
        deleteStudentUseCase.execute("A");

        //T
        assertEquals(1, studentMockRepository.deleteMethodCounter);
    }

}