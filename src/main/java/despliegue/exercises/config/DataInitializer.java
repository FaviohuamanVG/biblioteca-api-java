package despliegue.exercises.config;

import despliegue.exercises.models.Book;
import despliegue.exercises.models.User;
import despliegue.exercises.repositories.BookRepository;
import despliegue.exercises.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        // Inicializar Libros
        if (bookRepository.count() == 0) {
            List<Book> defaultBooks = Arrays.asList(
                new Book(null, "Don Quijote de la Mancha", "Miguel de Cervantes", Book.Status.AVAILABLE),
                new Book(null, "Cien años de soledad", "Gabriel García Márquez", Book.Status.AVAILABLE),
                new Book(null, "El Principito", "Antoine de Saint-Exupéry", Book.Status.AVAILABLE),
                new Book(null, "Harry Potter y la Piedra Filosofal", "J.K. Rowling", Book.Status.AVAILABLE),
                new Book(null, "Clean Code", "Robert C. Martin", Book.Status.AVAILABLE),
                new Book(null, "Criptografía para Niños", "Bruce Schneier", Book.Status.AVAILABLE)
            );
            bookRepository.saveAll(defaultBooks);
            System.out.println("✅ Base de datos inicializada con libros por defecto.");
        }

        // Inicializar algunos usuarios de prueba
        if (userRepository.count() == 0) {
            List<User> defaultUsers = Arrays.asList(
                new User(null, "Juan (Niño)", User.Role.KID),
                new User(null, "Ana (Joven)", User.Role.TEEN),
                new User(null, "Pedro (Adulto)", User.Role.ADULT)
            );
            userRepository.saveAll(defaultUsers);
            System.out.println("✅ Usuarios de prueba creados.");
        }
    }
}
