package com.example.reservationbookapi.mapper;

import com.example.reservationbookapi.dto.BookRequestDto;
import com.example.reservationbookapi.entity.BookEntity;

public class BookMapper {
    public static BookEntity mapBookEntityToBook(BookRequestDto bookRequestDto) {
        BookEntity bookEntity = new BookEntity();
        bookRequestDto.setAuthor(bookEntity.getAuthor());
        bookRequestDto.setTitle(bookEntity.getTitle());
        bookRequestDto.setPrice(bookEntity.getPrice());
        bookRequestDto.setQuantity(bookEntity.getQuantity());
        return bookEntity;

    }
}