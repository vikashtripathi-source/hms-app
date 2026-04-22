package com.hms.hospital.mapper;

import com.hms.hospital.dto.WardDetailsCreateDto;
import com.hms.hospital.dto.WardDetailsDto;
import com.hms.hospital.dto.WardDetailsUpdateDto;
import com.hms.hospital.entity.WardDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface WardDetailsMapper {

    WardDetailsMapper INSTANCE = Mappers.getMapper(WardDetailsMapper.class);

    DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    WardDetails toEntity(WardDetailsCreateDto wardCreateDto);

    @Mapping(target = "createdOn", expression = "java(ward.getCreatedOn() != null ? ward.getCreatedOn().format(DATE_TIME_FORMATTER) : null)")
    @Mapping(target = "modifiedOn", expression = "java(ward.getModifiedOn() != null ? ward.getModifiedOn().format(DATE_TIME_FORMATTER) : null)")
    WardDetailsDto toDto(WardDetails ward);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    void updateEntityFromDto(WardDetailsUpdateDto wardUpdateDto, @MappingTarget WardDetails ward);
}
