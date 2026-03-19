package despliegue.exercises.services;

import despliegue.exercises.models.Book;
import despliegue.exercises.models.Loan;
import despliegue.exercises.models.User;
import despliegue.exercises.repositories.BookRepository;
import despliegue.exercises.repositories.LoanRepository;
import despliegue.exercises.repositories.UserRepository;
import despliegue.exercises.utils.CodeGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Transactional
    public Loan borrowBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getStatus() != Book.Status.AVAILABLE) {
            throw new RuntimeException("Book is not available");
        }

        book.setStatus(Book.Status.BORROWED);
        bookRepository.save(book);

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setBook(book);
        loan.setBorrowDate(LocalDate.now());
        loan.setDueDate(calculateDueDate(user.getRole()));
        loan.setReturnCode(CodeGenerator.generateCode());
        loan.setStatus(Loan.LoanStatus.ACTIVE);

        return loanRepository.save(loan);
    }

    @Transactional
    public Loan returnBook(String returnCode) {
        Loan loan = loanRepository.findByReturnCode(returnCode)
                .orElseThrow(() -> new RuntimeException("Invalid return code"));

        if (loan.getStatus() == Loan.LoanStatus.RETURNED) {
            throw new RuntimeException("Book already returned");
        }

        loan.setStatus(Loan.LoanStatus.RETURNED);

        Book book = loan.getBook();
        book.setStatus(Book.Status.AVAILABLE);
        bookRepository.save(book);

        return loanRepository.save(loan);
    }

    private LocalDate calculateDueDate(User.Role role) {
        return switch (role) {
            case KID -> LocalDate.now().plusDays(14);
            case TEEN -> LocalDate.now().plusDays(10);
            case ADULT -> LocalDate.now().plusDays(7);
        };
    }
}
