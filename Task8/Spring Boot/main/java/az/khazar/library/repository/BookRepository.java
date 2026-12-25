package az.khazar.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import az.khazar.library.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);
}
