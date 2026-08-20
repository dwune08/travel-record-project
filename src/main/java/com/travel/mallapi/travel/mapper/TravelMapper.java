package com.travel.mallapi.travel.mapper;

import com.travel.mallapi.travel.dto.TravelDTO;
import com.travel.mallapi.travel.entity.Travel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TravelMapper {
    TravelDTO travelDTO(Travel travel);
}
