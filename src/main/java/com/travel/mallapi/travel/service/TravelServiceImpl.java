package com.travel.mallapi.travel.service;

import com.travel.mallapi.common.dto.PageRequestDTO;
import com.travel.mallapi.common.dto.PageResponseDTO;
import com.travel.mallapi.travel.dto.TravelDTO;
import com.travel.mallapi.travel.entity.Travel;
import com.travel.mallapi.travel.mapper.TravelMapper;
import com.travel.mallapi.travel.repository.TravelRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class TravelServiceImpl implements TravelService {
    private final TravelRepository travelRepository;
    private final TravelMapper travelMapper;

    @Override
    public Long register(TravelDTO travelDTO) {
        Travel travel = new Travel(travelDTO.getDestination(), travelDTO.getStartDate(), travelDTO.getEndDate(), travelDTO.getRating(), travelDTO.getContent());
        Travel savedTravel = travelRepository.save(travel);

        return savedTravel.getId();
    }

    private Travel getTravel(Long id) {
        return travelRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(id + "번 여행기록이 존재하지 않습니다."));
    }

    @Override
    public TravelDTO get(Long id) {
        Travel travel = getTravel(id);

        return travelMapper.travelDTO((travel));
    }

    @Override
    public void modify(TravelDTO travelDTO) {
        Travel travel = getTravel(travelDTO.getId());
        travel.changeDestination(travelDTO.getDestination());
        travel.changeStartDate(travelDTO.getStartDate());
        travel.changeEndDate(travelDTO.getEndDate());
        travel.changeRating(travelDTO.getRating());
        travel.changeContent(travelDTO.getContent());
    }

    @Override
    public void remove(Long id) {
        Travel travel = getTravel(id);
        travelRepository.delete(travel);
    }

    @Transactional(readOnly = true)
    public PageResponseDTO<TravelDTO> getList(PageRequestDTO pageRequestDTO) {
        List<Travel> travelList = travelRepository.findAll();

        Integer year = pageRequestDTO.getYear();

        // 1. 메모리 상에서 연도 필터링 및 id 내림차순 정렬
        List<TravelDTO> dtoList = travelList.stream()
                .filter(travel -> year == null ||
                        (travel.getStartDate() != null && travel.getStartDate().getYear() == year))
                .sorted(Comparator.comparing(Travel::getId).reversed())
                .map(travel -> travelMapper.travelDTO(travel))
                .collect(Collectors.toList());

        // 2. 프론트가 기대하는 PageResponseDTO 구조로 응답 생성
        return new PageResponseDTO<>(dtoList, pageRequestDTO, dtoList.size());
    }
}
