import java.io.*;
import java.util.*;

public class Agenda {
    private static final String DEFAULT_FILE = "agenda.dat";

    public static class Contact implements Serializable {
        private static final long serialVersionUID = 1L;
        public String name;
        public String phone;

        public Contact(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Contact> loadAgenda(String filename) {
        File f = new File(filename);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            Object o = in.readObject();
            return (List<Contact>) o;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void saveAgenda(List<Contact> contacts, String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(contacts);
        } catch (IOException e) {
            System.err.println("Error guardando la agenda: " + e.getMessage());
        }
    }

    public static void showAgenda(String filename) {
        List<Contact> contacts = loadAgenda(filename);
        if (contacts.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        contacts.sort(Comparator.comparing(c -> c.name.toLowerCase()));
        System.out.println("\nContactos guardados:");
        int i = 1;
        for (Contact c : contacts) {
            System.out.printf("%d. %s - %s\n", i++, c.name, c.phone);
        }
    }

    public static void addContact(String name, String phone, String filename) {
        List<Contact> contacts = loadAgenda(filename);
        contacts.add(new Contact(name.trim(), phone.trim()));
        saveAgenda(contacts, filename);
        System.out.println("Contacto '" + name + "' añadido.");
    }

    public static int deleteContactByName(String name, String filename) {
        List<Contact> contacts = loadAgenda(filename);
        String target = name.trim().toLowerCase();
        List<Contact> remaining = new ArrayList<>();
        for (Contact c : contacts) {
            if (!c.name.trim().toLowerCase().equals(target)) remaining.add(c);
        }
        int removed = contacts.size() - remaining.size();
        if (removed > 0) {
            saveAgenda(remaining, filename);
            System.out.println("Eliminados " + removed + " contacto(s) con el nombre '" + name + "'.");
        } else {
            System.out.println("No se encontró ningún contacto con el nombre '" + name + "'.");
        }
        return removed;
    }

    public static void runMenu(String filename) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Agenda de Teléfonos ---");
            System.out.println("1) Mostrar agenda");
            System.out.println("2) Añadir contacto");
            System.out.println("3) Eliminar contacto por nombre");
            System.out.println("4) Salir");
            System.out.print("Elige una opción: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    showAgenda(filename);
                    break;
                case "2":
                    System.out.print("Nombre: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Teléfono: ");
                    String phone = sc.nextLine().trim();
                    if (!name.isEmpty() && !phone.isEmpty()) {
                        addContact(name, phone, filename);
                    } else {
                        System.out.println("Nombre y teléfono no pueden estar vacíos.");
                    }
                    break;
                case "3":
                    System.out.print("Nombre a eliminar: ");
                    String delName = sc.nextLine().trim();
                    if (!delName.isEmpty()) deleteContactByName(delName, filename);
                    else System.out.println("Nombre no puede estar vacío.");
                    break;
                case "4":
                    System.out.println("Saliendo. Agenda guardada en " + filename);
                    sc.close();
                    return;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        }
    }

    public static void main(String[] args) {
        String file = DEFAULT_FILE;
        if (args.length > 0 && args[0] != null && !args[0].isEmpty()) {
            if (args[0].equals("--test")) {
                String testFile = "agenda_test.dat";
                File tf = new File(testFile);
                if (tf.exists()) tf.delete();
                addContact("Alice", "123-456", testFile);
                addContact("Bob", "555-999", testFile);
                System.out.println("Después de añadir:");
                showAgenda(testFile);
                deleteContactByName("Alice", testFile);
                System.out.println("Estado final:");
                showAgenda(testFile);
                if (tf.exists()) tf.delete();
                return;
            } else {
                file = args[0];
            }
        }
        runMenu(file);
    }
}
