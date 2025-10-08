import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Clase encargada de gestionar los usuarios de la biblioteca.
 * Permite agregar, buscar y mostrar usuarios, y consultar su historial de préstamos.
 */
public class UserManager {
    private ArrayList<User> users = new ArrayList<>(); // Lista de usuarios (ArrayList)

    /**
     * Agrega un usuario si no existe otro con el mismo ID.
     */
    public void addUser(User user) {
        if (searchById(user.getId()) == null) {
            users.add(user);
        } else {
            System.out.println("Ya existe un usuario con ese ID.");
        }
    }

    /**
     * Busca un usuario por ID.
     */
    public User searchById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) return user;
        }
        return null;
    }

    /**
     * Devuelve la lista completa de usuarios.
     */
    public List<User> getAllUsers() {
        return users;
    }

    /**
     * Devuelve el historial de préstamos de un usuario.
     */
    public List<Loan> getLoanHistory(String userId) {
        User user = searchById(userId);
        if (user != null) return user.getLoanHistory();
        return new ArrayList<>();
    }

    /**
     * Muestra todos los usuarios usando un Iterator.
     */
    public void showAllWithIterator() {
        Iterator<User> it = users.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    /**
     * Muestra un reporte de todos los usuarios.
     */
    public void report() {
        System.out.println("Reporte de usuarios:");
        for (User user : users) {
            System.out.println(user);
        }
    }
}