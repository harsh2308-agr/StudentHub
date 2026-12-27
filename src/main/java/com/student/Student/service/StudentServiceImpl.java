package com.student.Student.service;

import com.student.Student.dto.ApiResponseDTO;
import com.student.Student.dto.StudentDTO;
import com.student.Student.exception.StudentExistsException;
import com.student.Student.mapper.AddressMapper;
import com.student.Student.mapper.StudentMapper;
import com.student.Student.model.StudentEntity;
import com.student.Student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    StudentMapper studentMapper;

    @Autowired
    AddressMapper addressMapper;

    @Override
    public ApiResponseDTO<List<StudentDTO>> getAllStudents() {
        List<StudentDTO> students = new ArrayList<>();
        List<StudentEntity> studentEntityList = studentRepository.findAll();
        students = studentMapper.INSTANCE.getDTOListFromEntity(studentEntityList);
        ApiResponseDTO<List<StudentDTO>> responseDTO = new ApiResponseDTO<>("Fetched all students", students);
        return responseDTO;
    }

    @Override
    public ApiResponseDTO<StudentEntity> addStudent(StudentDTO studentDTO) {
        StudentEntity studentEntity = studentMapper.INSTANCE.getEntityFromDTO(studentDTO);
        ApiResponseDTO<StudentEntity> responseDTO;
        try {
            if(studentRepository.existsByEmail(studentEntity.email)) {
                throw new StudentExistsException("Student already exists with this email");
            } else {
                studentEntity = studentRepository.save(studentEntity);
                responseDTO = new ApiResponseDTO<>( "student added successfully.!!", studentEntity);
            }

        } catch (Exception e) {
            responseDTO = new ApiResponseDTO<>(e.getMessage(), null);
        }
        return responseDTO;
    }

    @Override
    public ApiResponseDTO<List<StudentDTO>> getStudentsByName(String studentName) {
        List<StudentEntity> studentEntityList = studentRepository.findByName(studentName);
        ApiResponseDTO<List<StudentDTO>> listApiResponseDTO;
        try {
            List<StudentDTO> studentDTOList = studentMapper.INSTANCE.getDTOListFromEntity(studentEntityList);
            if(studentDTOList.isEmpty()) {
                throw new StudentExistsException("No students found");
            } else {
                listApiResponseDTO = new ApiResponseDTO<>("students found", studentDTOList);
            }
        } catch (StudentExistsException e) {
            listApiResponseDTO = new ApiResponseDTO<>("students not found", null);
        }
        return listApiResponseDTO;
    }

    @Override
    public List<StudentDTO> getStudentsByCity(String city) {
        List<StudentEntity> studentList = studentRepository.findByAddressCity(city);
        List<StudentDTO> studentDTOList = studentMapper.INSTANCE.getDTOListFromEntity(studentList);
        return studentDTOList;
    }

    @Override
    public String deleteStudent(String email) {
        StudentEntity studentEntity = studentRepository.findByEmail(email);
        if(studentEntity!=null) {
            studentRepository.delete(studentEntity);
            return "student deleted successfully";
        }
        return "error deleting student";
    }

    @Override
    public StudentDTO editStudent(StudentDTO studentDTO) {
        StudentEntity studentEntity = studentRepository.findByEmail(studentDTO.email);
        studentEntity.setAddressEntity(addressMapper.INSTANCE.getEntityFromDTO(studentDTO.getAddress()));
        studentEntity.setName(studentDTO.name);
        studentEntity.setPhoneNumber(studentDTO.phoneNumber);
        studentEntity.setLastName(studentDTO.lastName);
        studentRepository.save(studentEntity);
        return studentMapper.INSTANCE.getDTOFromEntity(studentEntity);
    }
}
