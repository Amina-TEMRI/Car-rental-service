package com.coderdot.mappers;

import com.coderdot.dtos.CarDto;
import com.coderdot.entities.CarEntity;
import org.mapstruct.Mapping;

@org.mapstruct.Mapper(componentModel = "spring")
public interface CarMapper {

    @Mapping(target = "image", ignore = true)
    @Mapping(target = "returnedImage", source = "image")
    CarDto toDto(CarEntity carEntity);

//    @Mapping(target = "image", source = "image")
//    @Mapping(target = "returnedImage", ignore = true)
//    CarEntity toEntity(CarDto carDto);
}
