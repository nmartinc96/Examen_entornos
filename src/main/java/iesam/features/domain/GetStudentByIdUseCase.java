package iesam.features.domain;

public class GetStudentByIdUseCase {

    StudentRepository studentRepository;

    public GetStudentByIdUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student execute (String id){
        return studentRepository.getStudentById(id);
    }
}
