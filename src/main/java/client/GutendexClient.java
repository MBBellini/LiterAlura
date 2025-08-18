package client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import model.Book;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class GutendexClient {

    private final String API_URL = "https://gutendex.com/books";

    public List<Book> fetchBooks() {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(API_URL, GutendexResponse.class).getResults();
    }

    public List<Book> fetchBooksByAuthor(String author) {
        RestTemplate restTemplate = new RestTemplate();
        String url = API_URL + "?search=" + author;
        return restTemplate.getForObject(url, GutendexResponse.class).getResults();
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    static class GutendexResponse {
        private List<Book> results;

        public List<Book> getResults() {
            return results;
        }

        public void setResults(List<Book> results) {
            this.results = results;
        }
    }
}
