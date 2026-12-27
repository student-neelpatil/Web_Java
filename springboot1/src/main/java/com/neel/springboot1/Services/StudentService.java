package com.neel.springboot1.Services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.neel.springboot1.DTO.Studentdto;
import com.neel.springboot1.Entity.Student;
import com.neel.springboot1.Exceptions.CustomException;
import com.neel.springboot1.Repository.StudentRepo;

@Service
public class StudentService {
    
    private final StudentRepo studentrepo;

    public StudentService(StudentRepo studentrepo){
        this.studentrepo=studentrepo;
    }

       public void createStudentService(Studentdto studentdto){
          String email = studentdto.getEmail();

        if(studentrepo.existsByEmail(email)){
            throw new CustomException("Student with this email already exists",HttpStatus.ALREADY_REPORTED);
        }

        Student student=studentdto.mapToEntity();

          studentrepo.save(student);
    }


    public List<Studentdto>getAllStudentsService(){
        Student st=new Student();

       if(studentrepo.findAll().isEmpty()){
          throw new CustomException("there is no student data", HttpStatus.NOT_FOUND);
       } 

       Studentdto dto=new Studentdto();
       dto.setName(st.getName());
       dto.setAge(st.getAge());
    
        return studentrepo.findAll();
    }



    public Studentdto getStudentByIdService(Long id){
          return studentrepo.findById(id).orElseThrow(() ->
            new CustomException(
                "Student not found with id: " + id,
                HttpStatus.NOT_FOUND
            )
        );
    }

    public void updateStudentService(Long id, Studentdto updatedStudent){

        Studentdto existedStudent=studentrepo.findById(id).orElseThrow(() ->
            new CustomException(
                "Student not found with id: " + id,
                HttpStatus.NOT_FOUND
            )
        );

       existedStudent.setName(updatedStudent.getName());

       studentrepo.save(existedStudent);

    }

    public void deleteByIdService(Long id){
        if(!studentrepo.existsById(id)){
            throw  new CustomException("Student not existed with this id:"+ id,HttpStatus.NOT_FOUND);
        }

        studentrepo.deleteById(id);
    }
    

}
