package iesam.features.domain;

public class DeleteStudentUseCase {

    StudentRepository studentRepository;

    public DeleteStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void execute (String id){
        studentRepository.deleteStudent(id);
    }
}
