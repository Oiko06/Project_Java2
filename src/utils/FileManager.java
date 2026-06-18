import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    // Το όνομα του αρχείου στο οποίο θα αποθηκεύονται τα δεδομένα
    private static final String FILE_PATH = "tasks_data.dat";

    // Μέθοδος για αποθήκευση της λίστας με τις εργασίες
    public static void saveTasks(List<Task> tasks) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(tasks);
            System.out.println("Τα δεδομένα αποθηκεύτηκαν επιτυχώς!");
        } catch (IOException e) {
            System.err.println("Σφάλμα κατά την αποθήκευση: " + e.getMessage());
        }
    }

    // Μέθοδος για φορτωση της λίστας με τις εργασίες
    @SuppressWarnings("unchecked")
    public static List<Task> loadTasks() {
        File file = new File(FILE_PATH);
        // Αν το αρχείο δεν υπάρχει ακόμα, επιστρέφουμε μια άδεια λίστα
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Task>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Σφάλμα κατά τη φόρτωση: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}