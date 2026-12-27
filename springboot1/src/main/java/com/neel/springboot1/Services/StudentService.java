package com.neel.springboot1.Services;

import org.springframework.stereotype.Service;

import com.neel.springboot1.Entity.Student;
import com.neel.springboot1.Exceptions.StudentExisted;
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
            throw new StudentExisted("Student with this email already exists");
        }
          studentrepo.save(student);
    }

}
