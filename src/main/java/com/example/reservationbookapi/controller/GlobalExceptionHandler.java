package com.example.reservationbookapi.controller;

import com.example.reservationbookapi.constant.ExceptionCodes;
import com.example.reservationbookapi.exception.BookNotFoundException;
import com.example.reservationbookapi.exception.ExceptionResponse;
import com.example.reservationbookapi.exception.MaxReservationException;
import com.example.reservationbookapi.exception.NoStockException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse handleException(BookNotFoundException exception) {
        return new ExceptionResponse(ExceptionCodes.NOT_FOUND, exception.getMessage());
    }

    @ExceptionHandler(NoStockException.class)
    @ResponseStatus(BAD_REQUEST)
    public ExceptionResponse handleException(NoStockException exception) {
        return new ExceptionResponse(ExceptionCodes.NO_STOCK,exception.getMessage());
    }

    @ExceptionHandler(MaxReservationException.class)
    @ResponseStatus(BAD_REQUEST)
    public ExceptionResponse handleException(MaxReservationException exception) {
        return new ExceptionResponse(ExceptionCodes.MAX_RESERVATION, exception.getMessage());
    }
}
