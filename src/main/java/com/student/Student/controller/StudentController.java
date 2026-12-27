package com.student.Student.controller;

import com.student.Student.dto.ApiResponseDTO;
import com.student.Student.dto.StudentDTO;
import com.student.Student.exception.StudentExistsException;
import com.student.Student.model.StudentEntity;
import com.student.Student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/all")
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        ApiResponseDTO<List<StudentDTO>> studentDTOList = studentService.getAllStudents();
        return ResponseEntity.status(HttpStatus.OK).body(studentDTOList.getData());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponseDTO<StudentEntity>> addStudent(@Valid @RequestBody StudentDTO studentDTO) {
        ApiResponseDTO<StudentEntity> studentEntity = studentService.addStudent(studentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentEntity);
    }

    @GetMapping("/{name}")
    public ResponseEntity<ApiResponseDTO<List<StudentDTO>>> getStudentByName(@PathVariable String name) {

            ApiResponseDTO<List<StudentDTO>> studentDTOList = studentService.getStudentsByName(name);
            return ResponseEntity.status(HttpStatus.OK).body(studentDTOList);

    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<StudentDTO>> getStudentByCity(@PathVariable String city){
        List<StudentDTO> studentDTOList = studentService.getStudentsByCity(city);
        return ResponseEntity.status(HttpStatus.OK).body(studentDTOList);
    }

    @DeleteMapping("/delete/{email}")
    public ResponseEntity<String> deleteStudentByEmail(@PathVariable String email) {
        String res = studentService.deleteStudent(email);
        return ResponseEntity.status(HttpStatus.OK).body(res);
    }

    @PutMapping("/edit")
    public ResponseEntity<StudentDTO> editStudent(@RequestBody StudentDTO studentDTO) {
        StudentDTO studentDTO1 = studentService.editStudent(studentDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentDTO1);
    }
}
