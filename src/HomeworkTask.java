import java.time.LocalDate;

public class HomeworkTask extends CourseTask {
    private boolean requiresSubmission; // true αν πρέπει να παραδοθεί, false αν είναι

    public HomeworkTask(String id, String title, String description, LocalDate deadline, Priority priority, Course course, boolean requiresSubmission) {
        // Καλούμε τον κατασκευαστή της υπερκλάσης (CourseTask)
        super(id, title, description, deadline, priority, course);
        this.requiresSubmission = requiresSubmission;
    }

    public boolean isRequiresSubmission() { return requiresSubmission; }
    public void setRequiresSubmission(boolean requiresSubmission) { this.requiresSubmission = requiresSubmission; }
}