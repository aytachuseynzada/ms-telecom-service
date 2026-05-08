package com.example.mstelecom.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SmsRequestDto {
    private String phoneNumber;
    private String text;
}
