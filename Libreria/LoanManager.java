import java.util.*;

/**
 * Clase encargada de gestionar los préstamos y reservas de libros.
 * Utiliza Stack para historial y deshacer, y Queue para reservas FIFO.
 */
public class LoanManager {
    private Stack<Loan> loanStack = new Stack<>(); // Historial de préstamos (Stack)
    private Queue<Loan> loanQueue = new LinkedList<>(); // Cola de préstamos (no esencial aquí)
    private Map<String, Queue<User>> reservas = new HashMap<>(); // Reservas por libro (Queue FIFO)

    /**
     * Realiza un préstamo si el libro está disponible.
     * Si no, agrega al usuario a la cola de reservas.
     */
    public boolean loanBook(Book book, User user) {
        if (book == null || user == null) return false;
        if (!book.isAvailable()) {
            reserveBook(book, user);
            return false;
        }
        Loan loan = new Loan(book.getId(), user.getId(), java.time.LocalDate.now());
        loanStack.push(loan);
        loanQueue.offer(loan);
        book.setAvailable(false);
        user.addLoanToHistory(loan);
        return true;
    }

    /**
     * Devuelve un libro y lo marca como disponible.
     * Si hay reservas, presta automáticamente al siguiente usuario en la cola.
     */
    public boolean returnBook(String bookId, String userId, List<Book> books) {
        for (Loan loan : loanStack) {
            if (loan.getBookId().equals(bookId) && loan.getUserId().equals(userId)) {
                for (Book book : books) {
                    if (book.getId().equals(bookId)) {
                        book.setAvailable(true);
                        Queue<User> cola = reservas.get(bookId);
                        if (cola != null && !cola.isEmpty()) {
                            User nextUser = cola.poll();
                            loanBook(book, nextUser);
                            System.out.println("Libro reservado entregado automáticamente a: " + nextUser.getName());
                        }
                        break;
                    }
                }
                loanStack.remove(loan);
                return true;
            }
        }
        return false;
    }

    /**
     * Deshace el último préstamo realizado (función "deshacer").
     * Si hay reservas, presta automáticamente al siguiente usuario.
     */
    public boolean undoLastLoan(List<Book> books, List<User> users) {
        if (!loanStack.isEmpty()) {
            Loan lastLoan = loanStack.pop();
            for (Book book : books) {
                if (book.getId().equals(lastLoan.getBookId())) {
                    book.setAvailable(true);
                    Queue<User> cola = reservas.get(book.getId());
                    if (cola != null && !cola.isEmpty()) {
                        User nextUser = cola.poll();
                        loanBook(book, nextUser);
                        System.out.println("Libro reservado entregado automáticamente a: " + nextUser.getName());
                    }
                    break;
                }
            }
            for (User user : users) {
                if (user.getId().equals(lastLoan.getUserId())) {
                    user.getLoanHistory().remove(lastLoan);
                    break;
                }
            }
            return true;
        }
        return false;
    }

    /**
     * Agrega un usuario a la cola de reservas de un libro.
     */
    public boolean reserveBook(Book book, User user) {
        if (book.isAvailable()) return false;
        reservas.putIfAbsent(book.getId(), new LinkedList<>());
        Queue<User> cola = reservas.get(book.getId());
        if (!cola.contains(user)) {
            cola.offer(user);
            return true;
        }
        return false;
    }

    /**
     * Muestra todos los préstamos usando un Iterator.
     */
    public void showAllWithIterator() {
        Iterator<Loan> it = loanStack.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    /**
     * Muestra un reporte de todos los préstamos.
     */
    public void report() {
        System.out.println("Reporte de préstamos:");
        for (Loan loan : loanStack) {
            System.out.println(loan);
        }
    }
}