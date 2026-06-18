import java.io.Serializable;
public class Course {
    private String code;
    private String title;

    // Αυτός είναι ο "κατασκευαστής" (constructor).
    // Μας βοηθάει να φτιάχνουμε νέα μαθήματα δίνοντας κατευθείαν τον κωδικό και τον τίτλο.
    public class Course implements Serializable(String code, String title) {
        this.code = code;
        this.title = title;
    }

    // Αυτές οι μέθοδοι (getters) μας επιτρέπουν να διαβάζουμε τον κωδικό και τον τίτλο
    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }
}