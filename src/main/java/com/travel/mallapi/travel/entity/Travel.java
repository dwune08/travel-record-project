package com.travel.mallapi.travel.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "tbl_travel")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Travel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String destination;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private int rating;

    private String content;

    public Travel(String destination, LocalDate startDate, LocalDate endDate, int rating, String content) {
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rating = rating;
        this.content = content;
    }

    public void changeDestination(String destination) {
        this.destination = destination;
    }
    public void changeStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public void changeEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public void changeRating(int rating) {
        this.rating = rating;
    }
    public void changeContent(String content) {
        this.content = content;
    }
}
