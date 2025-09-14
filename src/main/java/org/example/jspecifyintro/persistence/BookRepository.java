package org.example.jspecifyintro.persistence;

import org.example.jspecifyintro.model.Book;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@NullMarked
public interface BookRepository extends JpaRepository<Book, Long> {
}
