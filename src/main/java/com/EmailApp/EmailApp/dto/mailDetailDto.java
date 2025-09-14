package com.EmailApp.EmailApp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class mailDetailDto {
    private String toMail;
    private String message;
    private String subject;
}
