package com.travel.mallapi.travel.service;

import com.travel.mallapi.travel.dto.TravelDTO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
@Slf4j
public class TravelServiceTests {
    @Autowired
    private TravelService travelService;

    @Test
    public void testRegister() {
        TravelDTO travelDTO = new TravelDTO();
        travelDTO.setDestination("한국-경주");
        travelDTO.setStartDate(LocalDate.now().minusDays(10));
        travelDTO.setEndDate(LocalDate.now().minusDays(6));
        travelDTO.setContent("...");

        Long id = travelService.register(travelDTO);
        log.info("등록된 여행기록 번호: {}", id);
    }
}
