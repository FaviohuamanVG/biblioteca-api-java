package despliegue.exercises.controllers;

import despliegue.exercises.models.Loan;
import despliegue.exercises.services.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin("*")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/borrow")
    public Loan borrowBook(@RequestParam Long userId, @RequestParam Long bookId) {
        return loanService.borrowBook(userId, bookId);
    }

    @PostMapping("/return")
    public Loan returnBook(@RequestParam String returnCode) {
        return loanService.returnBook(returnCode);
    }
}
