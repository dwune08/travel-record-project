package com.travel.mallapi.travel.repository;

import com.travel.mallapi.travel.entity.Travel;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.annotation.Commit;

import java.time.LocalDate;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Slf4j
public class TravelRepositoryTests {
    @Autowired
    private TravelRepository travelRepository;

    private void printTravel(Travel travel) {
        log.info("여행번호: {}", travel.getId());
        log.info("장소: {}", travel.getDestination());
        log.info("출발일: {}", travel.getStartDate());
        log.info("도착일: {}", travel.getEndDate());
        log.info("별점: {}", travel.getRating());
        log.info("기록: {}", travel.getContent());
    }

    @Test
    @Commit
    public void testInsertDummyData() {
        String[] destinations = {"베트남-나트랑", "중국-사천", "스페인-마드리드", "스코틀랜드-아일라섬"};

        for (int i = 1; i <= 100; i++) {
            // 1. 시작일: 오늘 기준으로 i일 전 날짜 (과거)
            LocalDate startDate = LocalDate.now().minusDays(i + (int)(Math.random() * 5));

            // 2. 종료일: 시작일 기준 1일 ~ 7일 뒤 날짜 (시작일 <= 종료일 보장)
            LocalDate endDate = startDate.plusDays((int)(Math.random() * 7) + 1);

            Travel travel = new Travel(
                    destinations[(int) (Math.random() * destinations.length)] + "..." + i,
                    startDate,
                    endDate,
                    (int)(Math.random() * 5) + 1, // 별점도 1~5점으로 범위 세팅 (0점 방지)
                    "즐거운 여행 기록 " + i
            );

            travelRepository.save(travel);
        }
    }

    @Test
    public void testRead() {
        Long id = 33L;
        Travel travel = travelRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(id + "번 여행 기록이 존재하지 않습니다."));
        log.info("데이터 조회({}):", id);
        printTravel(travel);
    }

    @Test
    @Commit
    public void testModify() {
        Long id = 99L;
        Travel travel = travelRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(id + "번 여행 기록이 존재하지 않습니다."));
        travel.changeDestination("한국-거제");
        travel.changeContent("야호");
        printTravel(travel);
    }

    @Test
    @Commit
    public void testDelete() {
        Long id = 88L;
        if (travelRepository.existsById(id)) {
            travelRepository.deleteById(id);
            log.info("{}번 여행기록을 삭제했습니다.", id);
        } else {
            log.info("{}번 여행기록이 존재하지 않습니다.", id);
        }
    }
}
