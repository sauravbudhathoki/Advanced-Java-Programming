package unit6javafx.qn2filechooser;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class DocPickerFX extends Application {

    @Override
    public void start(Stage stg) {
        stg.setTitle("Document Picker");

        Button browseBtn = new Button("Browse files...");
        Label  nameLine  = new Label("File: (none)");
        Label  pathLine  = new Label("Path: -");
        Label  sizeLine  = new Label("Size: -");

        browseBtn.setOnAction(ev -> {
            FileChooser fc = new FileChooser();
            fc.setTitle("Choose a document");
            fc.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("All Files", "*.*"),
                    new FileChooser.ExtensionFilter("Text",     "*.txt", "*.md"),
                    new FileChooser.ExtensionFilter("Images",   "*.png", "*.jpg")
            );

            File f = fc.showOpenDialog(stg);
            if (f != null) {
                nameLine.setText("File: " + f.getName());
                pathLine.setText("Path: " + f.getAbsolutePath());
                sizeLine.setText("Size: " + humanReadable(f.length()));
            } else {
                nameLine.setText("File: (none)");
                pathLine.setText("Path: -");
                sizeLine.setText("Size: -");
            }
        });

        VBox pane = new VBox(12, browseBtn, nameLine, pathLine, sizeLine);
        pane.setPadding(new Insets(20));

        stg.setScene(new Scene(pane, 540, 240));
        stg.show();
    }

    private String humanReadable(long bytes) {
        if (bytes < 1024)             return bytes + " B";
        if (bytes < 1024L * 1024)     return String.format("%.2f KB", bytes / 1024.0);
        if (bytes < 1024L * 1024 * 1024) return String.format("%.2f MB", bytes / (1024.0 * 1024));
        return String.format("%.2f GB", bytes / (1024.0 * 1024 * 1024));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
