package service;

import client.GutendexClient;
import model.Book;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final GutendexClient client;

    public BookService(GutendexClient client) {
        this.client = client;
    }

    public List<Book> getAllBooks() {
        return client.fetchBooks();
    }

    public List<Book> getBooksByAuthor(String author) {
        return client.fetchBooksByAuthor(author);
    }
}