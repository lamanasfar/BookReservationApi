package com.example.reservationbookapi.exception;

public class MaxReservationException  extends RuntimeException{
    public MaxReservationException(String message){
        super(message);
    }
}
