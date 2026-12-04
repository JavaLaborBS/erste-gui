package kurs.todo;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class App extends Application {

    private final ObservableList<String> aufgaben = FXCollections.observableArrayList();
    private final Label statusZeile = new Label();

    @Override
    public void start(Stage stage) {
        // Oben: die Eingabezeile

        TextField eingabe = new TextField();
        eingabe.setPromptText("Neue Aufgabe eingeben ...");
        HBox.setHgrow(eingabe, Priority.ALWAYS);
        Button hinzufuegen = new Button("Hinzufügen");
        hinzufuegen.getStyleClass().add("primary"); // CSS-Klasse für den Button
        HBox eingabeZeile = new HBox(8, eingabe, hinzufuegen);

        // Mitte: die Liste in der die gesamten Aufgaben angezeigt werden

        ListView<String> liste = new ListView<>(aufgaben);
        liste.setPlaceholder(new Label("Noch keine Aufgaben. Trag oben die erste ein."));

        // Unten: Aktionen und Statusanzeige
        Button entfernen = new Button("Ausgewählte entfernen");
        entfernen.disableProperty().bind(liste.getSelectionModel().selectedItemProperty().isNull());
        Button alleLoeschen = new Button("Alle löschen");
        alleLoeschen.disableProperty().bind(Bindings.isEmpty(aufgaben));
        Button info = new Button("Info");
        HBox buttonZeile = new HBox(8, entfernen, alleLoeschen, info);
        BorderPane unten = new BorderPane();
        unten.setLeft(buttonZeile);
        unten.setRight(statusZeile);

        BorderPane wurzel = new BorderPane();
        wurzel.setPadding(new Insets(12));
        wurzel.setTop(eingabeZeile);
        wurzel.setCenter(liste);
        wurzel.setBottom(unten);
        BorderPane.setMargin(liste, new Insets(8, 0, 8, 0));

        // Verhalten

        hinzufuegen.setOnAction(e -> {

            String text = eingabe.getText().trim();
            if (text.isEmpty()) {
                statusZeile.setText("Bitte zuerst Text eingeben.");
                return;
            }

            aufgaben.add(text);
            eingabe.clear();
            eingabe.requestFocus();
            aktualisiereStatus();
        });
        eingabe.setOnAction(e -> hinzufuegen.fire()); // Wenn Enter

        entfernen.setOnAction(e -> {
            String auswahl = liste.getSelectionModel().getSelectedItem();
            if (auswahl != null) {
                aufgaben.remove(auswahl);
                aktualisiereStatus();
            }
        });

        // Wenn entf gedrück -> fire entfernen
        liste.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.DELETE) {
                entfernen.fire();
            }
        });

        liste.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                String aufgabe = liste.getSelectionModel().getSelectedItem();

                if (aufgabe != null && !aufgabe.startsWith("✔ ")) {
                    int index = liste.getSelectionModel().getSelectedIndex();
                    aufgaben.set(index, "✔ " + aufgabe);
                    statusZeile.setText("Aufgabe als erledigt markiert!");
                }
            }

        });

        alleLoeschen.setOnAction(e -> {
            Alert bestaetigung = new Alert(Alert.AlertType.CONFIRMATION);
            bestaetigung.initOwner(stage);
            bestaetigung.setTitle("Alle Aufgaben löschen");
            bestaetigung.setHeaderText("Wirklich alle Aufgaben löschen?");
            bestaetigung.setContentText("Diese Aktion kann nicht rückgängig gemacht werden.");

            // Zeigt dialog an und wartet, bis Schaltfläche ausgewählt wird.
            // Wird das Dialogfenster geschlossen (ButtonType.CANCEL) wird das als Abbrechen
            // behandelt
            // Bei ButtonType.OK werden alle Aufgaben gelöscht.
            if (bestaetigung.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK)
                aufgaben.clear();

            aktualisiereStatus();
        });

        info.setOnAction(e -> InfoFenster.zeigen(stage));

        aktualisiereStatus();

        // Mit der Wurzel alles zusammenfügen
        Scene scene = new Scene(wurzel, 560, 360);
        scene.getStylesheets().add(App.class.getResource("style.css").toExternalForm());
        stage.setTitle("Aufgabenliste");
        stage.setScene(scene);
        stage.show();
    }

    private void aktualisiereStatus() {
        statusZeile.setText(aufgaben.size() + " Aufgabe(n) offen");
    }
}
