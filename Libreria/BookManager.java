import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Clase encargada de gestionar la colección de libros.
 * Permite agregar, eliminar, buscar y mostrar libros.
 */
public class BookManager {
    private ArrayList<Book> books = new ArrayList<>(); // Lista de libros (ArrayList)

    /**
     * Agrega un libro si no existe otro con el mismo ID.
     */
    public void addBook(Book book) {
        if (searchById(book.getId()) == null) {
            books.add(book);
        } else {
            System.out.println("Ya existe un libro con ese ID.");
        }
    }

    /**
     * Elimina un libro por ID.
     */
    public boolean removeBook(String id) {
        return books.removeIf(book -> book.getId().equals(id));
    }

    /**
     * Busca un libro por ID.
     */
    public Book searchById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) return book;
        }
        return null;
    }

    /**
     * Busca libros por título (puede devolver varios).
     */
    public List<Book> searchByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) result.add(book);
        }
        return result;
    }

    /**
     * Busca libros por autor (puede devolver varios).
     */
    public List<Book> searchByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) result.add(book);
        }
        return result;
    }

    /**
     * Devuelve la lista completa de libros.
     */
    public List<Book> getAllBooks() {
        return books;
    }

    /**
     * Muestra todos los libros usando un Iterator.
     */
    public void showAllWithIterator() {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    /**
     * Muestra un reporte de todos los libros.
     */
    public void report() {
        System.out.println("Reporte de libros:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}