package com.example.reservationbookapi.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookRequestDto {
    @Column(name = "title")
    private String title;
    @Column(name = "author")
    private String author;
    @Column(name = "publish_date")
    private Date publishDate;
    @Column(name = "quantity")
    private int quantity;
    @Column(name = "price")
    private double price;
}
