package com.tinbrains.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tinbrains.backend.models.Author;
import com.tinbrains.backend.repositories.AuthorRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AuthorService {
    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    public Author create(Author author) {
        return repository.save(author);
    }

    public Author read(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found: " + id));
    }

    public List<Author> getAll() {
        return repository.findAll();
    }
    
    public Author update(Author author, Long id) {
        read(id);
        author.setId(id);
        return repository.save(author);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
