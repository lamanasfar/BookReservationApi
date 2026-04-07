package com.example.reservationbookapi.mapper;

import com.example.reservationbookapi.dto.UserRequestDto;
import com.example.reservationbookapi.entity.UserEntity;

public class UserMapper {
    public static UserEntity mapToUserEntity(UserRequestDto userRequestDto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(userRequestDto.getUsername());
        userEntity.setEmail(userRequestDto.getEmail());

        return userEntity;
    }


}