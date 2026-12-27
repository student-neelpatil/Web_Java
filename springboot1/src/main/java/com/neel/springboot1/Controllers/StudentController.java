package com.neel.springboot1.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.neel.springboot1.DTO.Studentdto;
import com.neel.springboot1.Entity.Student;
import com.neel.springboot1.Services.StudentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    
    @PostMapping("/create")
    public void  createStudent(@Valid @RequestBody Studentdto student) {
          studentService.createStudentService(student);

   }

   @GetMapping("/students")
   public List<Studentdto>getAllStudents() {
       return studentService.getAllStudentsService();
   }
   

   @GetMapping("/{id}")
   public Studentdto getStudentById(@Valid @PathVariable Long id) {
       return studentService.getStudentByIdService(id);
   }
   
   @PutMapping("students/{id}")
   public void updateStudent(@Valid @PathVariable Long id, @RequestBody Studentdto updatedStudent) {
       
         studentService.updateStudentService(id, updatedStudent);   
   }
    
   @DeleteMapping("/students/{id}")
   public void deleteStudent(@Valid@PathVariable Long id) {
       studentService.deleteByIdService(id);
   }
}
