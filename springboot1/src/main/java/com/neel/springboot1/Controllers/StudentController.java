package com.neel.springboot1.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.neel.springboot1.Entity.Student;
import com.neel.springboot1.Services.StudentService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    
    @PostMapping("/create")
    public void  createStudent(@RequestBody Student student) {
          studentService.createStudentService(student);

   }

   @GetMapping("/students")
   public List<Student>getAllStudents() {
       return studentService.getAllStudentsService();
   }
   
    

}
