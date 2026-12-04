package at.pyte.kurs.todo;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class InfoFenster {
    
    private InfoFenster() {
    }

    public static void zeigen(Stage besitzer) {
        Label titel = new Label("Aufgabenliste 1.0");
        titel.getStyleClass().add("titel");
        Label text = new Label("Meine erste JavaFX-Anwendung");
        Button schliessen = new Button("Schließen");

        VBox box = new VBox(12, titel, text, schliessen);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(24));
        
        Stage fenster = new Stage();
        fenster.initOwner(besitzer);
        fenster.initModality(Modality.APPLICATION_MODAL);
        fenster.setTitle("Info");
        Scene scene = new Scene(box, 280, 160);
        scene.getStylesheets().addAll(besitzer.getScene().getStylesheets());
        fenster.setScene(scene);

        schliessen.setOnAction(e -> fenster.close());
        fenster.showAndWait();
    }   
}
