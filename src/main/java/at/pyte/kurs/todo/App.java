package at.pyte.kurs.todo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Label hallo = new Label("Hallo JavaFX"); // Label ist ein GUI-Element, das Text anzeigt
        Scene scene = new Scene(new StackPane(hallo), 420, 360); // Scene ist ein Container für GUI-Elemente, der in
                                                                 // einem Stage angezeigt wird
        stage.setTitle("Aufgabenliste"); // Stage ist das Fenster, in dem die Scene angezeigt wird
        stage.setScene(scene); // Scene wird dem Stage zugewiesen
        stage.show(); // Stage wird angezeigt
    }
}