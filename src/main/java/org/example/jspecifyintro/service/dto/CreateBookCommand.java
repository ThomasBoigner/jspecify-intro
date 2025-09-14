package org.example.jspecifyintro.service.dto;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public record CreateBookCommand(
        @Nullable
        String title,
        @Nullable
        String author,
        @Nullable
        String description
) { }
