import java.time.LocalDate;

public class AppointmentTask extends PersonalTask {
    private String contactPerson; // Με ποιον έχουμε ραντεβού

    public AppointmentTask(String id, String title, String description, LocalDate deadline, Priority priority, String location, String contactPerson) {
        // Καλούμε τον κατασκευαστή της υπερκλάσης (PersonalTask)
        super(id, title, description, deadline, priority, location);
        this.contactPerson = contactPerson;
    }

    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
}