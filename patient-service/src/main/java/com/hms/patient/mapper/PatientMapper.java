package com.hms.patient.mapper;

import com.hms.patient.dto.PatientDto;
import com.hms.patient.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    
    PatientMapper INSTANCE = Mappers.getMapper(PatientMapper.class);

    Patient toEntity(PatientDto patientDto);

    PatientDto toDto(Patient patient);

    void updateEntityFromDto(PatientDto patientDto, @MappingTarget Patient patient);
}
