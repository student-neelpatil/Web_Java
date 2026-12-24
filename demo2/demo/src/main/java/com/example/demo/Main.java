package main.java.com.example.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import main.java.com.example.demo.Controller.StudentController;

public class Main
{
    
    public static void main(String[] args) {
       ApplicationContext context =new AnnotationConfigApplicationContext(AppConfig.class);

     
       StudentController studentController = context.getBean(StudentController.class);
        
       Student student = new Student();

       studentController.addStudent(student);
    }
}