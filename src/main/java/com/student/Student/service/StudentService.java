package com.student.Student.service;

import com.student.Student.dto.ApiResponseDTO;
import com.student.Student.dto.StudentDTO;
import com.student.Student.model.StudentEntity;
import org.springframework.stereotype.Service;

import java.util.List;


public interface StudentService {

    public ApiResponseDTO<List<StudentDTO>> getAllStudents();

    public ApiResponseDTO<StudentEntity> addStudent(StudentDTO studentDTO);

    public ApiResponseDTO<List<StudentDTO>> getStudentsByName(String name);

    public List<StudentDTO> getStudentsByCity(String city);

    public String deleteStudent(String email);

    public StudentDTO editStudent(StudentDTO student);
}
