import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Task implements Serializable {
    // Ενθυλάκωση δεδομένων: τα πεδία είναι private
    private String id;
    private String title;
    private String description;
    private LocalDate creationDate;
    private LocalDate deadline;
    private Status status;       // Το Enum που φτιάξαμε!
    private Priority priority;   // Το άλλο Enum που φτιάξαμε!

    // Σύνθεση: Μια λίστα που κρατάει τις υπενθυμίσεις αυτής της εργασίας
    private List<Reminder> reminders;

    // Ο κατασκευαστής
    public Task(String id, String title, String description, LocalDate deadline, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.creationDate = LocalDate.now(); // Παίρνει αυτόματα τη σημερινή ημερομηνία
        this.deadline = deadline;
        this.status = Status.PENDING;        // Κάθε νέα εργασία ξεκινάει ως "Εκκρεμεί"
        this.priority = priority;
        this.reminders = new ArrayList<>();  // Ξεκινάει με άδεια λίστα υπενθυμίσεων
    }

    // --- Getters (Για να διαβάζουμε τις τιμές) ---
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getCreationDate() { return creationDate; }
    public LocalDate getDeadline() { return deadline; }
    public Status getStatus() { return status; }
    public Priority getPriority() { return priority; }
    public List<Reminder> getReminders() { return reminders; }

    // --- Setters (Για να αλλάζουμε τις τιμές αργότερα) ---
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public void setStatus(Status status) { this.status = status; }
    public void setPriority(Priority priority) { this.priority = priority; }

    // Μέθοδος για να προσθέτουμε μια νέα υπενθύμιση στη λίστα
    public void addReminder(Reminder reminder) {
        this.reminders.add(reminder);
    }
}