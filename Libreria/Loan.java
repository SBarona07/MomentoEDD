import java.time.LocalDate;

/**
 * Clase que representa un préstamo de libro.
 * Relaciona un libro, un usuario y la fecha del préstamo.
 */
public class Loan {
    private String bookId;      // ID del libro prestado
    private String userId;      // ID del usuario que tomó el préstamo
    private LocalDate loanDate; // Fecha del préstamo

    /**
     * Constructor para crear un préstamo.
     */
    public Loan(String bookId, String userId, LocalDate loanDate) {
        this.bookId = bookId;
        this.userId = userId;
        this.loanDate = loanDate;
    }

    // Métodos getter
    public String getBookId() { return bookId; }
    public String getUserId() { return userId; }
    public LocalDate getLoanDate() { return loanDate; }

    /**
     * Representación en texto del préstamo.
     */
    @Override
    public String toString() {
        return "Loan [bookId: " + bookId + " |userId: " + userId + " |date: " + loanDate + "]";
    }
}