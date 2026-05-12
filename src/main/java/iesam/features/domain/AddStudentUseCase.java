package iesam.features.domain;

public class AddStudentUseCase {

    StudentRepository studentRepository;

    public AddStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void execute (Student student){
        studentRepository.addStudent(student);
    }
}
