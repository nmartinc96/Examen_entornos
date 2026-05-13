package iesam.features.domain;

import iesam.mocks.StudentMockRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddStudentUseCaseTest {
    StudentMockRepository studentMockRepository;
    AddStudentUseCase addStudentUseCase;

    @Test
    public void shouldCallToCounterMethodWhenExecuteUseCase (){

        //G
        studentMockRepository = new StudentMockRepository();
        addStudentUseCase = new AddStudentUseCase(studentMockRepository);
        Student student = new Student("A","A","A","A","A");

        //W
        addStudentUseCase.execute(student);

        //T
        assertEquals(1, studentMockRepository.saveMethodCounter);
    }

}