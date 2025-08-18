package repository;

import model.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.BookService;

import java.util.List;

@RestController
public class BookRepository  {
    private final BookService service;

    public BookRepository(BookService service) {
        this.service = service;
    }

    @GetMapping("/books")
    public List<Book> getBooks(@RequestParam(required = false) String author) {
        if (author != null && !author.isBlank()) {
            return service.getBooksByAuthor(author);
        }
        return service.getAllBooks();
    }
}
