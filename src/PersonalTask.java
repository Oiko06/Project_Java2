import java.time.LocalDate;

public abstract class PersonalTask extends Task {
    // Επιπλέον πεδίο μόνο για τις προσωπικές/διοικητικές υποχρεώσεις
    private String location;

    public PersonalTask(String id, String title, String description, LocalDate deadline, Priority priority, String location) {
        // Ξανά, η super περνάει τα βασικά στοιχεία στην Task
        super(id, title, description, deadline, priority);
        this.location = location;
    }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}