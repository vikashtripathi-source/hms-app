package com.hms.hospital.mapper;

import com.hms.hospital.dto.HospitalDetailsCreateDto;
import com.hms.hospital.dto.HospitalDetailsDto;
import com.hms.hospital.dto.HospitalDetailsUpdateDto;
import com.hms.hospital.entity.HospitalDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.Year;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface HospitalDetailsMapper {

    HospitalDetailsMapper INSTANCE = Mappers.getMapper(HospitalDetailsMapper.class);

    DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Mapping(target = "establishedYear", expression = "java(hospitalCreateDto.getEstablishedYear() != null ? java.time.Year.of(hospitalCreateDto.getEstablishedYear()) : null)")
    HospitalDetails toEntity(HospitalDetailsCreateDto hospitalCreateDto);

    @Mapping(target = "createdOn", expression = "java(hospital.getCreatedOn() != null ? hospital.getCreatedOn().format(DATE_TIME_FORMATTER) : null)")
    @Mapping(target = "modifiedOn", expression = "java(hospital.getModifiedOn() != null ? hospital.getModifiedOn().format(DATE_TIME_FORMATTER) : null)")
    @Mapping(target = "establishedYear", expression = "java(hospital.getEstablishedYear() != null ? hospital.getEstablishedYear().getValue() : null)")
    HospitalDetailsDto toDto(HospitalDetails hospital);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "huid", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "establishedYear", expression = "java(hospitalUpdateDto.getEstablishedYear() != null ? java.time.Year.of(hospitalUpdateDto.getEstablishedYear()) : null)")
    void updateEntityFromDto(HospitalDetailsUpdateDto hospitalUpdateDto, @MappingTarget HospitalDetails hospital);
}
