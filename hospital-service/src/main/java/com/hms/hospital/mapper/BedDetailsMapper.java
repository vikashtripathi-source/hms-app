package com.hms.hospital.mapper;

import com.hms.hospital.dto.BedDetailsCreateDto;
import com.hms.hospital.dto.BedDetailsDto;
import com.hms.hospital.dto.BedDetailsUpdateDto;
import com.hms.hospital.entity.BedDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface BedDetailsMapper {

    BedDetailsMapper INSTANCE = Mappers.getMapper(BedDetailsMapper.class);

    DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    BedDetails toEntity(BedDetailsCreateDto bedCreateDto);

    @Mapping(target = "createdOn", expression = "java(bed.getCreatedOn() != null ? bed.getCreatedOn().format(DATE_TIME_FORMATTER) : null)")
    @Mapping(target = "modifiedOn", expression = "java(bed.getModifiedOn() != null ? bed.getModifiedOn().format(DATE_TIME_FORMATTER) : null)")
    @Mapping(target = "isActive", source = "isActive")
    BedDetailsDto toDto(BedDetails bed);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    void updateEntityFromDto(BedDetailsUpdateDto bedUpdateDto, @MappingTarget BedDetails bed);
}
