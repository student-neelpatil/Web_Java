package com.neel.springboot1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.neel.springboot1.Controllers.StudentController;
import com.neel.springboot1.Entity.Student;




@SpringBootApplication
public class Springboot1Application {

	public static void main(String[] args) {
		//ApplicationContext context=//
		SpringApplication.run(Springboot1Application.class, args);

		// Student student=new Student();
        
		// StudentController studentcontroller=context.getBean(StudentController.class);
		// studentcontroller.createStudent(student);

	}

}
