package com.example.reservationbookapi.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ReservationRequestDto {
    @Column(name = "reservation_date")
    private LocalDateTime reservationDate;
    private int userId;
    private int bookId;
    private String reservationStatus;
}

