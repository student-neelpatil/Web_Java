package com.neel.springboot1.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.neel.springboot1.Entity.Student;
import com.neel.springboot1.Exceptions.CustomException;
import com.neel.springboot1.Repository.StudentRepo;

@Service
public class StudentService {
    
    private final StudentRepo studentrepo;

    public StudentService(StudentRepo studentrepo){
        this.studentrepo=studentrepo;
    }

       public void createStudentService(Student student){
          String email = student.getEmail();

        if(studentrepo.existsByEmail(email)){
            throw new CustomException("Student with this email already exists",HttpStatus.ALREADY_REPORTED);
        }
          studentrepo.save(student);
    }


    public List<Student>getAllStudentsService(){
       if(studentrepo.findAll().isEmpty()){
          throw new CustomException("there is no student data", HttpStatus.NOT_FOUND);
       } 
        return studentrepo.findAll();
    }

    public Optional<Student> getStudentByIdService(Long id){
        Optional<Student> student =studentrepo.findById(id);
        if(!studentrepo.existsById(id)){
            throw new CustomException("Student not found with id: " + id, HttpStatus.NOT_FOUND);
        }

        return student;
    }
    

}
