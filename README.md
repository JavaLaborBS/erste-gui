# Lab 03: Erste GUI, die Aufgabenliste

| | |
|---|---|
| Name | Auer Alexander|
| Klasse | 2aAPC|
| Datum | 04.12.2026 |

## 1. Ziel

Die Anwendung ist eine Aufgabenliste. Ich kann Aufgaben hinzufügen, erledigen markieren und einzelne oder alle Aufgaben löschen. Über den Info-Button öffnet sich ein weiteres Fenster.

## 2. Meine Schritte

Beschreibe jeden Schritt in Stichworten und füge je einen Screenshot ein.

### Schritt 1: Fenster anzeigen

- Ich habe ein JavaFX-Fenster mit dem Titel „Aufgabenliste“ erstellt.
- Im Fenster wird die Begrüßung „Hallo JavaFX“ angezeigt.

![Schritt 1](docs/First_Window.png)

### Schritt 2: Oberfläche bauen

Ich habe `BorderPane` für die Hauptaufteilung und `HBox` für nebeneinanderliegende Elemente verwendet.

| Container oder Element | Ort im Fenster | Aufgabe |
|---|---|---|
| `BorderPane` | Hauptfenster | Teilt das Fenster in Bereiche |
| `HBox` | Oben und unten | Ordnet Eingabe und Buttons nebeneinander an |
| `ListView` | Mitte | Zeigt die Aufgaben |

![Schritt 2](docs/Second_Layout.png)

### Schritt 3: Oberfläche aktiv machen

- Aufgaben lassen sich per Button oder Enter hinzufügen.
- Leere Eingaben werden abgelehnt; ausgewählte Aufgaben kann ich entfernen.

![Schritt 3: Eingabe prüfen](docs/Third_input_validate.png)
![Schritt 3: Aufgaben hinzufügen](docs/Third_Added_Tasks.png)
![Schritt 3: Aufgabe entfernen](docs/Third_Remove_task.png)

### Schritt 4: Zweites Fenster

- Der Info-Button öffnet ein zweites, modales Fenster.

![Info-Fenster](docs/Fourth_Info_Dialogue.png)

### Schritt 5: Gestaltung mit CSS

- Ich habe die Oberfläche mit CSS gestaltet.

![Fertige App](docs/Fifth_CSS.png)

## 3. Meine Erweiterungen

Ich habe die ersten drei Erweiterungen umgesetzt.

### Erweiterung 1:

```java
liste.setOnKeyPressed(e -> {
    if (e.getCode() == KeyCode.DELETE) {
        entfernen.fire();
    }
});
```

Der Handler prüft, ob die Entf-Taste gedrückt wurde. Dann löst `entfernen.fire()` den bereits eingerichteten Entfernen-Button aus. So kann ich eine ausgewählte Aufgabe auch mit der Tastatur löschen.

### Erweiterung 2:

```java
if (aufgabe != null && !aufgabe.startsWith("✔ ")) {
    int index = liste.getSelectionModel().getSelectedIndex();
    aufgaben.set(index, "✔ " + aufgabe);
}
```

Bei einem Doppelklick prüfe ich zuerst, ob eine Aufgabe ausgewählt ist und noch kein Häkchen hat. Danach ersetze ich den Eintrag in der ObservableList durch die Variante mit vorangestelltem Häkchen. So wird die Aufgabe als erledigt markiert.

### Erweiterung 3: Alle Aufgaben löschen

Der Button **Alle löschen** öffnet zuerst einen Bestätigungsdialog. Nur wenn ich auf **OK** klicke, werden alle Aufgaben mit `aufgaben.clear()` entfernt. Wenn ich abbreche oder das Dialogfenster schließe, bleiben die Aufgaben erhalten.

```java
if (bestaetigung.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
    aufgaben.clear();
}
```

## 4. Verständnisfragen

1. `Stage` ist das Fenster, `Scene` dessen Inhalt und ein Layout-Container ordnet die Elemente darin an.
2. Ein Event-Handler ist Code, der auf ein Ereignis reagiert. Bei einem Button wird er mit `setOnAction(...)` gesetzt.
3. `Modality.APPLICATION_MODAL` blockiert das Hauptfenster, bis das Info-Fenster geschlossen wird.
4. Die `ObservableList` meldet Änderungen automatisch an die `ListView`.

## 5. Probleme und Lösungen

| Problem | Lösung |
|---|---|
| Leere Aufgaben wurden hinzugefügt | Eingabe mit `trim()` prüfen und leere Texte ablehnen |

## 6. Quellen und Hilfsmittel

Verwendet: Aufgabenstellung und JavaFX-Unterrichtsmaterial. Thomas Milowiz für Bilder, da ich keine eigenen Screenshots machen konnte.
