package com.coderdot.mappers;

import com.coderdot.dtos.BookACarDto;
import com.coderdot.entities.BookACar;
import org.springframework.stereotype.Component;

@Component
public class BookACarMapper {

    public BookACarDto toDto(BookACar bookACar) {
        BookACarDto dto = new BookACarDto();
        dto.setId(bookACar.getId());
        dto.setFromDate(bookACar.getFromDate());
        dto.setToDate(bookACar.getToDate());
        dto.setDays(bookACar.getDays());
        dto.setAmount(bookACar.getAmount());
        dto.setBookCarStatus(bookACar.getBookCarStatus());

        dto.setUserId(bookACar.getUser().getId());
        dto.setUsername(bookACar.getUser().getName());
        dto.setEmail(bookACar.getUser().getEmail());

        return dto;
    }
}
