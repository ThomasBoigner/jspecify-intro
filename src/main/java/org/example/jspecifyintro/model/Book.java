package org.example.jspecifyintro.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.Objects;

@Entity
@Getter
@ToString
@EqualsAndHashCode
@NullMarked
public class Book {
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    @Nullable
    private String description;

    public Book(@Nullable String title, @Nullable String author, @Nullable String description) {
        this();

        this.setTitle(title);
        this.setAuthor(author);
        this.setDescription(description);
    }

    public Book() {
        id = 1L;
        title = "";
        author = "";
    }

    public void setTitle(@Nullable String title) {
        Objects.requireNonNull(title, "title must not be null");
        this.title = title;
    }

    public void setAuthor(@Nullable String author) {
        Objects.requireNonNull(author, "author must not be null");
        this.author = author;
    }

    public void setDescription(@Nullable String description) {
        this.description = description;
    }
}
