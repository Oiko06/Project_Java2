import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Ο τίτλος του παραθύρου
        primaryStage.setTitle("Διαχείριση Υποχρεώσεων Φοιτητή");

        // Το βασικό layout (τακτοποιεί τα στοιχεία κάθετα)
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));

        // Δημιουργία μερικών απλών στοιχείων (ετικέτα και κουμπί)
        Label welcomeLabel = new Label("Καλώς ήρθες στο Σύστημα Οργάνωσης!");
        Button btnAddTask = new Button("Προσθήκη Υποχρέωσης");

        // Προσθήκη των στοιχείων στο layout
        root.getChildren().addAll(welcomeLabel, btnAddTask);

        // Δημιουργία της "σκηνής" (παράθυρο) με διαστάσεις 600x400
        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);

        // Εμφάνιση του παραθύρου
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}