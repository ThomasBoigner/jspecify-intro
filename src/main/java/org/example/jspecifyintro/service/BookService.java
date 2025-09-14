package org.example.jspecifyintro.service;

import lombok.RequiredArgsConstructor;
import org.example.jspecifyintro.model.Book;
import org.example.jspecifyintro.persistence.BookRepository;
import org.example.jspecifyintro.service.dto.BookDto;
import org.example.jspecifyintro.service.dto.CreateBookCommand;
import org.jspecify.annotations.NullMarked;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor

@Service
@Transactional
@NullMarked
public class BookService {
    private final BookRepository bookRepository;

    public List<BookDto> getBooks() {
        return bookRepository.findAll().stream().map(BookDto::new).toList();
    }

    public BookDto createBook(CreateBookCommand command) {
        Book book = new Book(command.title(), command.author(), command.description());

        return new BookDto(bookRepository.save(book));
    }
}
