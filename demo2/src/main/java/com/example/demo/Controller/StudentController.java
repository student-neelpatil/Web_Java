package main.java.com.example.demo.Controller;


import main.java.com.example.demo.Services.StudentService;

@RestController
@RequestMapping("/api")
public class StudentController {
    
    private final StudentService studentservice;

    @Autowired
    public StudentController(StudentService studentservice){
        this.studentservice=studentservice;
    }
    
    @PostMapping("/addStudent")
    public Student addStudent(@RequestBody Student student){
        return studentservice.addStudent(student);
    }
}
