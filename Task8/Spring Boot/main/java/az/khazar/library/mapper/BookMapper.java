package az.khazar.library.mapper;

import org.springframework.stereotype.Component;

import az.khazar.library.dto.BookResponse;
import az.khazar.library.dto.CreateBookRequest;
import az.khazar.library.entity.Book;

@Component
public class BookMapper {

    public Book toEntity(CreateBookRequest request) {
        Book book = new Book();
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setIsbn(request.isbn());
        book.setPages(request.pages());
        book.setAvailable(true); // yeni kitab həmişə mövcuddur
        return book;
    }

    public BookResponse toResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor(), book.isAvailable());
    }
}
