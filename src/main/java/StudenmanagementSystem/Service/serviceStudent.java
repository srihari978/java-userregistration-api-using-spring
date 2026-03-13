package StudenmanagementSystem.Service;
import StudenmanagementSystem.Entity.Student;
import StudenmanagementSystem.Repository.studentRepository;

@org.springframework.stereotype.Service
public class serviceStudent {
    private studentRepository repo;
    public serviceStudent(studentRepository repo){
        this.repo=repo;
    }
    public Student addstudent(Student student){
        return repo.save(student);
    }
    public Student getId(Long id){
        return repo.findById(id).orElse(null);
    }
    public void deleteID(Long id){
        repo.deleteById(id);
    }
}
