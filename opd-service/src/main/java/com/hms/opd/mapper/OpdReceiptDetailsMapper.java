package com.hms.opd.mapper;

import com.hms.opd.dto.OpdReceiptDetailsDto;
import com.hms.opd.entity.OpdReceiptDetails;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OpdReceiptDetailsMapper {
    
    OpdReceiptDetailsMapper INSTANCE = Mappers.getMapper(OpdReceiptDetailsMapper.class);

    OpdReceiptDetails toEntity(OpdReceiptDetailsDto receiptDetailsDto);

    OpdReceiptDetailsDto toDto(OpdReceiptDetails receiptDetails);

    void updateEntityFromDto(OpdReceiptDetailsDto receiptDetailsDto, 
                           @MappingTarget OpdReceiptDetails receiptDetails);
}
