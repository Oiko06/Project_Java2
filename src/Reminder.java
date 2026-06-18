import java.io.Serializable;
import java.time.LocalDateTime;

public class Reminder {
    private LocalDateTime reminderTime;
    private String message;

    // Ο κατασκευαστής για να δημιουργούμε γρήγορα νέες υπενθυμίσεις
    public class Reminder implements Serializable(LocalDateTime reminderTime, String message) {
        this.reminderTime = reminderTime;
        this.message = message;
    }

    // Οι getters για να διαβάζουμε την ώρα και το μήνυμα
    public LocalDateTime getReminderTime() {
        return reminderTime;
    }

    public String getMessage() {
        return message;
    }
}