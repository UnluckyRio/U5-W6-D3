package com.example.U5_W6_D3.controllers;

import com.example.U5_W6_D3.entities.Author;
import com.example.U5_W6_D3.exceptions.BadRequestException;
import com.example.U5_W6_D3.payloads.AuthorDTO;
import com.example.U5_W6_D3.services.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    // GET /authors - con paginazione e ordinamento
    @GetMapping
    public Page<Author> getAllAuthors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "cognome") String sortBy
    ) {
        return authorService.findAll(page, size, sortBy);
    }

    // GET /authors/{id}
    @GetMapping("/{id}")
    public Author getAuthorById(@PathVariable UUID id) {
        return authorService.findById(id);
    }

    // POST /authors
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author createAuthor(@RequestBody @Valid AuthorDTO authorDTO, BindingResult validation) {
        if (validation.hasErrors()) {
            String messages = validation.getAllErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .collect(Collectors.joining(", "));
            throw new BadRequestException(messages);
        }
        return authorService.save(authorDTO);
    }

    // PUT /authors/{id}
    @PutMapping("/{id}")
    public Author updateAuthor(@PathVariable UUID id, @RequestBody @Valid AuthorDTO authorDTO, BindingResult validation) {
        if (validation.hasErrors()) {
            String messages = validation.getAllErrors().stream()
                    .map(ObjectError::getDefaultMessage)
                    .collect(Collectors.joining(", "));
            throw new BadRequestException(messages);
        }
        return authorService.findByIdAndUpdate(id, authorDTO);
    }

    // DELETE /authors/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAuthor(@PathVariable UUID id) {
        authorService.findByIdAndDelete(id);
    }
}

