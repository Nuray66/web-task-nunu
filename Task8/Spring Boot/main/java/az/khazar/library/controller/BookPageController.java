package az.khazar.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import az.khazar.library.dto.CreateBookRequest;
import az.khazar.library.exception.DuplicateIsbnException;
import az.khazar.library.service.BookService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/books")
public class BookPageController {

    private final BookService service;

    public BookPageController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pageTitle", "Kitablar");
        model.addAttribute("books", service.findAllBooks());
        return "books";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("pageTitle", "Kitab əlavə et");
        model.addAttribute("book", new BookForm());
        return "book-form";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("pageTitle", "Kitab məlumatı");
        model.addAttribute("book", service.findBookById(id));
        return "book-details";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("book") BookForm form,
                         BindingResult result,
                         RedirectAttributes ra,
                         Model model) {
        model.addAttribute("pageTitle", "Kitab əlavə et");
        if (result.hasErrors()) {
            return "book-form";
        }
        try {
            service.create(new CreateBookRequest(
                    form.getTitle(), form.getAuthor(), form.getIsbn(), form.getPages()));
        } catch (DuplicateIsbnException ex) {
            result.rejectValue("isbn", "duplicate", ex.getMessage());
            return "book-form";
        }
        ra.addFlashAttribute("message", "Kitab saxlanıldı.");
        return "redirect:/books";
    }
}
