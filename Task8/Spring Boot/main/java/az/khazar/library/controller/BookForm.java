package az.khazar.library.controller;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// record yox, class: forma sahələri üçün setter-lər lazımdır
public class BookForm {

    @NotBlank(message = "Ad mütləqdir")
    @Size(max = 200, message = "Ad çox uzundur")
    private String title;

    @NotBlank(message = "Müəllif mütləqdir")
    private String author;

    @Pattern(regexp = "\\d{13}", message = "ISBN 13 rəqəmdən ibarət olmalıdır")
    private String isbn;

    @NotNull(message = "Səhifə sayı mütləqdir")
    @Min(value = 1, message = "Kitabda ən azı 1 səhifə olmalıdır")
    private Integer pages;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Integer getPages() {
        return pages;
    }

    public void setPages(Integer pages) {
        this.pages = pages;
    }
}
