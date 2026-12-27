package com.student.Student.mapper;

import com.student.Student.dto.AddressDTO;
import com.student.Student.model.AddressEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    AddressMapper INSTANCE = Mappers.getMapper(AddressMapper.class);

    AddressEntity getEntityFromDTO(AddressDTO address);

    AddressDTO getDTOFromEntity(AddressEntity address);

    List<AddressEntity> getEntityListFromDTO(List<AddressDTO> addressList);

    List<AddressDTO> getDTOListFromEntity(List<AddressEntity> addressList);
}
