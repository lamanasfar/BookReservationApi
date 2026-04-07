package com.example.reservationbookapi.repository;

import com.example.reservationbookapi.entity.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository  extends JpaRepository<ReservationEntity,Integer> {
   // int countByUserIdAndReservationStatus(int userId, String reservationStatus);

    List<ReservationEntity> findByReservationDateBefore(LocalDateTime twoHoursAgo);


}
