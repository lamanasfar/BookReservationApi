package com.example.reservationbookapi.mapper;

import com.example.reservationbookapi.dto.ReservationRequestDto;
import com.example.reservationbookapi.entity.BookEntity;
import com.example.reservationbookapi.entity.ReservationEntity;
import com.example.reservationbookapi.entity.UserEntity;

import java.time.LocalDateTime;

public class ReservationMapper {
    public static ReservationEntity mapToReservation(ReservationRequestDto reservationRequestDto) {
        ReservationEntity entity = new ReservationEntity();
        entity.setUserId(reservationRequestDto.getUserId());
        entity.setBookId(reservationRequestDto.getBookId());
        entity.setReservationDate(LocalDateTime.now());
        return  entity;

    }
}