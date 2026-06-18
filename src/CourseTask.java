import java.time.LocalDate;

public abstract class CourseTask extends Task {
    // Σύνθεση: Κάθε τέτοια εργασία ανήκει σε ένα συγκεκριμένο μάθημα
    private Course course;

    public CourseTask(String id, String title, String description, LocalDate deadline, Priority priority, Course course) {
        // Η λέξη super καλεί τον κατασκευαστή της μαμάς κλάσης (Task)
        super(id, title, description, deadline, priority);
        this.course = course;
    }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}