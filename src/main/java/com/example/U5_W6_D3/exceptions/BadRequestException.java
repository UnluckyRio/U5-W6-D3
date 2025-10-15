package com.example.U5_W6_D3.exceptions;

import lombok.Getter;

import java.util.List;

@Getter
public class BadRequestException extends RuntimeException {
    private List<String> errorsList;

    public BadRequestException(String message) {
        super(message);
    }

    public BadRequestException(List<String> errorsList) {
        super("Errori di validazione");
        this.errorsList = errorsList;
    }
}

