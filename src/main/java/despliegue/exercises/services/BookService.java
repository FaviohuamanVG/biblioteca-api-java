package despliegue.exercises.services;

import despliegue.exercises.models.Book;
import despliegue.exercises.repositories.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> addBooks(List<Book> books) {
        return bookRepository.saveAll(books);
    }
}
