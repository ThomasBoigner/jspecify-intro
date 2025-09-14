package org.example.jspecifyintro.presentation;

import lombok.RequiredArgsConstructor;
import org.example.jspecifyintro.service.BookService;
import org.example.jspecifyintro.service.dto.BookDto;
import org.example.jspecifyintro.service.dto.CreateBookCommand;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor

@NullMarked
@RestController
@RequestMapping(value = BookController.BASE_URL)
public class BookController {
    private final BookService bookService;

    public static final String BASE_URL = "/api/book";
    public static final String PATH_INDEX = "/";
    public static final String PATH_VAR_ID = "/{id}";
    public static final String ROUTE_ID = BASE_URL + PATH_VAR_ID;

    @GetMapping({"", PATH_INDEX})
    public HttpEntity<List<BookDto>> getBooks() {
        List<BookDto> books = bookService.getBooks();
        return (books.isEmpty())
                ? ResponseEntity.noContent().build()
                : ResponseEntity.ok(books);
    }

    @PostMapping({"", PATH_INDEX})
    public HttpEntity<BookDto> createBook(@RequestBody CreateBookCommand command) {
        BookDto book = bookService.createBook(command);
        return ResponseEntity.created(createSelfLink(book)).body(book);
    }

    private URI createSelfLink(BookDto bookDto) {
        return UriComponentsBuilder.fromPath(ROUTE_ID)
                .uriVariables(Map.of("id", bookDto.id()))
                .build().toUri();
    }
}
