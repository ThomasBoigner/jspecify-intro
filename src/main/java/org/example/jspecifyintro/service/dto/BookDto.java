package org.example.jspecifyintro.service.dto;

import org.example.jspecifyintro.model.Book;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public record BookDto (
        Long id,
        String title,
        String author,
        @Nullable
        String description
){
    public BookDto(Book book) {
        this(book.getId(), book.getTitle(), book.getAuthor(), book.getDescription());
    }
}
