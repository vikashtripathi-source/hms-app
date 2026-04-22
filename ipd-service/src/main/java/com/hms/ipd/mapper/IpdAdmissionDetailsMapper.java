package com.hms.ipd.mapper;

import com.hms.ipd.dto.IpdAdmissionDetailsDto;
import com.hms.ipd.entity.IpdAdmissionDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface IpdAdmissionDetailsMapper {
    
    IpdAdmissionDetailsMapper INSTANCE = Mappers.getMapper(IpdAdmissionDetailsMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    IpdAdmissionDetails toEntity(IpdAdmissionDetailsDto admissionDetailsDto);

    IpdAdmissionDetailsDto toDto(IpdAdmissionDetails admissionDetails);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    void updateEntityFromDto(IpdAdmissionDetailsDto admissionDetailsDto, 
                           @MappingTarget IpdAdmissionDetails admissionDetails);
}
