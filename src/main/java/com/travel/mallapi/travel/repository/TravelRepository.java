package com.travel.mallapi.travel.repository;

import com.travel.mallapi.travel.entity.Travel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelRepository extends JpaRepository<Travel, Long> {
}
