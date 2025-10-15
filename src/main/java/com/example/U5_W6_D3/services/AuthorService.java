package com.example.U5_W6_D3.services;

import com.example.U5_W6_D3.entities.Author;
import com.example.U5_W6_D3.exceptions.BadRequestException;
import com.example.U5_W6_D3.exceptions.NotFoundException;
import com.example.U5_W6_D3.payloads.AuthorDTO;
import com.example.U5_W6_D3.repositories.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    // GET - Lista autori con paginazione
    public Page<Author> findAll(int page, int size, String sortBy) {
        if (size > 100) size = 100;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return authorRepository.findAll(pageable);
    }

    // GET - Singolo autore
    public Author findById(UUID id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Autore con id " + id + " non trovato"));
    }

    // POST - Crea autore
    public Author save(AuthorDTO authorDTO) {
        // Verifica che l'email non sia già in uso
        if (authorRepository.existsByEmail(authorDTO.email())) {
            throw new BadRequestException("L'email " + authorDTO.email() + " è già in uso");
        }

        Author author = new Author();
        author.setNome(authorDTO.nome());
        author.setCognome(authorDTO.cognome());
        author.setEmail(authorDTO.email());
        author.setDataDiNascita(authorDTO.dataDiNascita());
        author.setAvatar(authorDTO.avatar());

        return authorRepository.save(author);
    }

    // PUT - Modifica autore
    public Author findByIdAndUpdate(UUID id, AuthorDTO authorDTO) {
        Author author = this.findById(id);

        // Verifica che l'email non sia già in uso da un altro autore
        if (!author.getEmail().equals(authorDTO.email()) && authorRepository.existsByEmail(authorDTO.email())) {
            throw new BadRequestException("L'email " + authorDTO.email() + " è già in uso");
        }

        author.setNome(authorDTO.nome());
        author.setCognome(authorDTO.cognome());
        author.setEmail(authorDTO.email());
        author.setDataDiNascita(authorDTO.dataDiNascita());
        author.setAvatar(authorDTO.avatar());

        return authorRepository.save(author);
    }

    // DELETE - Elimina autore
    public void findByIdAndDelete(UUID id) {
        Author author = this.findById(id);
        authorRepository.delete(author);
    }
}

