package main.java.com.example.demo.Services;
import main.java.com.example.demo.Repository.StudentRepository;

@Service
public class StudentService {
    
    private final StudentRepository studentRepoistory;

    @Autowired
    public StudentService(StudentRepository studentRepoistory) {
        this.studentRepoistory = studentRepoistory;
    }

    public Student addStudent(Student student){
        return studentRepoistory.save(student);
    }

}
