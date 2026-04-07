package com.example.reservationbookapi.controller;


import com.example.reservationbookapi.dto.ReservationRequestDto;
import com.example.reservationbookapi.repository.ReservationRepository;
import com.example.reservationbookapi.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationRepository reservationRepository;

    @PostMapping
    public void addReservation(@RequestBody ReservationRequestDto reservationRequestDto) {
        reservationService.createReservation(reservationRequestDto);
    }
    @PostMapping("/{reservationId}/approved")
    public void  reservationApproved (@PathVariable int reservationId,
                                      @RequestParam(required = false) int adminId){
        reservationService.reservationApproved(reservationId,adminId);
    }
}