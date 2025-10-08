import java.util.LinkedList;

/**
 * Clase que representa un usuario de la biblioteca.
 * Cada usuario tiene un historial de préstamos.
 */
public class User {
    private String id;                   // Identificador único del usuario
    private String name;                 // Nombre del usuario
    private LinkedList<Loan> loanHistory; // Historial de préstamos (LinkedList)

    /**
     * Constructor para crear un usuario nuevo.
     */
    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.loanHistory = new LinkedList<>();
    }

    // Métodos getter y para acceder al historial
    public String getId() { return id; }
    public String getName() { return name; }
    public LinkedList<Loan> getLoanHistory() { return loanHistory; }

    /**
     * Agrega un préstamo al historial del usuario.
     */
    public void addLoanToHistory(Loan loan) {
        loanHistory.add(loan);
    }

    /**
     * Representación en texto del usuario.
     */
    @Override
    public String toString() {
        return "User [id: " + id + " |Name: " + name + "]";
    }
}