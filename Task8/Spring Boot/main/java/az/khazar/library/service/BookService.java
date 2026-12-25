package az.khazar.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import az.khazar.library.dto.BookResponse;
import az.khazar.library.dto.CreateBookRequest;
import az.khazar.library.entity.Book;
import az.khazar.library.exception.BookNotFoundException;
import az.khazar.library.exception.DuplicateIsbnException;
import az.khazar.library.mapper.BookMapper;
import az.khazar.library.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository repository;
    private final BookMapper mapper;

    public BookService(BookRepository repository, BookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // ---- REST üçün (DTO qaytarır) ----

    public BookResponse create(CreateBookRequest request) {
        if (repository.existsByIsbn(request.isbn())) {
            throw new DuplicateIsbnException(request.isbn());
        }
        Book saved = repository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    public List<BookResponse> findAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    public BookResponse findById(Long id) {
        return mapper.toResponse(findBookById(id));
    }

    // ---- Thymeleaf səhifələri üçün (səhifəyə pages və isbn də lazımdır) ----

    public List<Book> findAllBooks() {
        return repository.findAll();
    }

    public Book findBookById(Long id) {
        return repository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }
}
