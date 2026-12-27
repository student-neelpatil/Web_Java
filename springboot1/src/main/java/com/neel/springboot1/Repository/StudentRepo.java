package com.neel.springboot1.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.neel.springboot1.DTO.Studentdto;
import com.neel.springboot1.Entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Studentdto, Long> {


    boolean existsByEmail(String email);

    boolean existsById(Long id);
}