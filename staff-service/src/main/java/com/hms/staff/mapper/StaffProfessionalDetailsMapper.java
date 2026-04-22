package com.hms.staff.mapper;

import com.hms.staff.dto.StaffProfessionalDetailsDto;
import com.hms.staff.entity.StaffProfessionalDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface StaffProfessionalDetailsMapper {
    
    StaffProfessionalDetailsMapper INSTANCE = Mappers.getMapper(StaffProfessionalDetailsMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "active", ignore = true)
    StaffProfessionalDetails toEntity(StaffProfessionalDetailsDto professionalDetailsDto);

    StaffProfessionalDetailsDto toDto(StaffProfessionalDetails professionalDetails);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "active", ignore = true)
    void updateEntityFromDto(StaffProfessionalDetailsDto professionalDetailsDto, 
                           @MappingTarget StaffProfessionalDetails professionalDetails);
}
