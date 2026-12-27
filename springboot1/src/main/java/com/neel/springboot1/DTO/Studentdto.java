package com.neel.springboot1.DTO;

import org.hibernate.validator.constraints.Length;

import com.neel.springboot1.Entity.Student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Studentdto {

    @NotBlank(message="name cannot be blank")
    private String name;

    @NotNull(message = "age cannot be null")
    @Min(value=0,message="age cannot be less than 0")
    private Integer age;


    @Email(message="email should be valid")
    private String email;

    @NotNull(message = "roll number cannot be null")
    @Length(max=5,min=5,message = "roll number should be of 5 digits")
    private Integer rollNo;


    @NotBlank(message="subject cannot be blank")
    private String subject;


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }


    public Integer getAge() {
        return age;
    }


    public void setAge(Integer age) {
        this.age = age;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public Integer getRollNo() {
        return rollNo;
    }


    public void setRollNo(Integer rollNo) {
        this.rollNo = rollNo;
    }


    public String getSubject() {
        return subject;
    }


    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Student mapToEntity() {

        Student student = new Student();

        student.setName(this.name);
        student.setAge(this.age);
        student.setEmail(this.email);
        student.setRollNo(this.rollNo);
        student.setSubject(this.subject);

        return student;
    }


    public static Studentdto mapToDTO(Student student) {

    Studentdto dto = new Studentdto();

    dto.setName(student.getName());
    dto.setAge(student.getAge());
    dto.setEmail(student.getEmail());
    dto.setRollNo(student.getRollNo());

    return dto;
}


    

    
}
