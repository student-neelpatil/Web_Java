package main.java.com.example.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import main.java.com.example.demo.Entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {
    
}
