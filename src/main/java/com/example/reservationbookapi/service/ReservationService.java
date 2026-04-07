package com.example.reservationbookapi.service;

import com.example.reservationbookapi.dto.ReservationRequestDto;
import com.example.reservationbookapi.entity.BookEntity;
import com.example.reservationbookapi.entity.ReservationEntity;
import com.example.reservationbookapi.entity.UserEntity;
import com.example.reservationbookapi.exception.BookNotFoundException;
import com.example.reservationbookapi.exception.MaxReservationException;
import com.example.reservationbookapi.mapper.ReservationMapper;
import com.example.reservationbookapi.repository.BookRepository;
import com.example.reservationbookapi.repository.ReservationRepository;
import com.example.reservationbookapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final ReservationRepository reservationRepository;

    public void createReservation(ReservationRequestDto reservationRequestDto) {
        var user = fetchUserIfExistsAndActive(reservationRequestDto.getUserId());
        var book = fetchBookIfExists(reservationRequestDto.getBookId());

        activeReservationLimit(reservationRequestDto);
        var reservation = ReservationMapper.mapToReservation(reservationRequestDto);
        reservation.setReservationStatus("Pending");
        reservationRepository.save(reservation);


    }
    public void reservationApproved(int reservationId,int adminId){
        var reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));//GLOBAL
        var admin = userRepository.findById(adminId).orElseThrow(() -> new RuntimeException("Admin not found"));//global
        if(!admin.getRole().equals("Admin"))
            throw new RuntimeException("User is not admin");

        reservation.setReservationStatus("Accepted");

        reservationRepository.save(reservation);
    }



//    @Scheduled(fixedRate = 60000)
//    public void deleteOldReservations() {
//        LocalDateTime twoHoursAgo = LocalDateTime.now().minusHours(2);
//        List<ReservationEntity> oldReservations = reservationRepository.findByReservationDateBefore(twoHoursAgo);
//        reservationRepository.deleteAll(oldReservations);
//    }
    private BookEntity fetchBookIfExists(int bookId) {
        return bookRepository.findById(bookId).orElseThrow(() -> new BookNotFoundException("Book not found"));
    }
    private UserEntity fetchUserIfExistsAndActive(int userId){
        var user  =  userRepository.findById(userId).orElseThrow();
        if(!user.isStatus())
            throw new RuntimeException("User not active"); //global
        return user;

    }
    private void activeReservationLimit(ReservationRequestDto reservationRequestDto){
        int reservationCount = reservationRepository.countByUserIdAndReservationStatus(reservationRequestDto.getUserId(),"Pending");
        if (reservationCount >= 3) {
            throw new MaxReservationException("User can reserve max 3 books");
        }

    }

}
