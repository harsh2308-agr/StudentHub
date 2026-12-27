package com.student.Student.repository;

import com.student.Student.model.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    List<StudentEntity> findByName(String studentName);
    StudentEntity findByEmail(String email);
    List<StudentEntity> findByAddressCity(String city);

    boolean existsByEmail(String email);
}
