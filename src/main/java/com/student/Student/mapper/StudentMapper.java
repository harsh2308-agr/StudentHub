package com.student.Student.mapper;

import com.student.Student.dto.StudentDTO;
import com.student.Student.model.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentMapper INSTANCE = Mappers.getMapper(StudentMapper.class);

    StudentEntity getEntityFromDTO(StudentDTO student);

    StudentDTO getDTOFromEntity(StudentEntity student);

    List<StudentEntity> getEntityListFromDTO(List<StudentDTO> studentList);

    List<StudentDTO> getDTOListFromEntity(List<StudentEntity> studentList);
}
