package com.travel.mallapi.travel.service;

import com.travel.mallapi.common.dto.PageRequestDTO;
import com.travel.mallapi.common.dto.PageResponseDTO;
import com.travel.mallapi.travel.dto.TravelDTO;

import java.util.List;

public interface TravelService {
    Long register(TravelDTO travelDTO);
    TravelDTO get(Long id);
    void modify(TravelDTO travelDTO);
    void remove(Long id);
    PageResponseDTO<TravelDTO> getList(PageRequestDTO pageRequestDTO);
}
