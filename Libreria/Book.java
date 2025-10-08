/**
 * Clase que representa un libro en la biblioteca.
 * Contiene información básica y el estado de disponibilidad.
 */
public class Book {
    private String id;         // Identificador único del libro (puede ser ISBN)
    private String title;      // Título del libro
    private String author;     // Autor del libro
    private String category;   // Categoría del libro (simple, tipo String)
    private boolean available; // Indica si el libro está disponible para préstamo

    /**
     * Constructor para crear un libro nuevo.
     */
    public Book(String id, String title, String author, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.available = true; // Por defecto, el libro está disponible
    }

    // Métodos getter y setter para acceder a los atributos
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    /**
     * Representación en texto del libro, útil para mostrar en reportes y búsquedas.
     */
    @Override
    public String toString() {
        return "Book [id: " + id + " |Title: " + title + " |Author: " + author + " |Category: " + category + " |Available: " + available + "]";
    }
}