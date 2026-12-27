package com.neel.springboot1.Services;

import java.util.List;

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
        return studentrepo.findAll();
    }
    

}
