package com.example.U5_W6_D3.payloads;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record BlogPostDTO(
        @NotEmpty(message = "Il titolo è obbligatorio")
        String title,

        @NotEmpty(message = "Il contenuto è obbligatorio")
        String content,

        @NotNull(message = "Il tempo di lettura è obbligatorio")
        @Min(value = 1, message = "Il tempo di lettura deve essere almeno 1 minuto")
        Integer readingTime,

        @NotNull(message = "L'ID dell'autore è obbligatorio")
        UUID authorId
) {
}

