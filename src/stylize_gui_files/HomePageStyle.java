package stylize_gui_files;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class HomePageStyle extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

    }

    /**
     * Returns a label that is modified by various asthetic settings
     * @param word The word that belongs in the label
     * @return the modified label
     */
    public Label HomePageLabelStyle (String word) {
        Label label = new Label(word);

        // Make label pretty
        label.setTextFill(Color.web(Colours.DARK_OLIVE));

        label.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN + ";-fx-background-radius: " + 12 + "px;");
        label.setAlignment(Pos.CENTER);
        label.setMaxWidth(200);
        label.setMinHeight(40);
        label.setFont(new Font("Trebuchet MS", 20));

        return label;
    }

    /**
     * Returns the standard visual format for a homepage label.
     * @param word the word to show in the label
     * @return a styled home page label
     */
    public HBox HomePageLabel (String word) {

        String LABEL_STYLE = "-fx-background-color: " + Colours.DARK_GREEN + "; -fx-background-radius: " + 12 + "px";

        // Make and style label text
        Label t = new Label(" " + word + " ");
        t.setTextFill(Color.web(Colours.DARK_OLIVE));
        t.setFont(Font.font("Trebuchet MS", FontWeight.BOLD, 25));

        // Style the rest of label
        t.setPrefHeight(35);
        t.setPrefWidth(130);
        t.setAlignment(Pos.CENTER);
        t.setStyle(LABEL_STYLE);

        // Make label
        HBox label = new HBox();
        label.getChildren().addAll(t);
        label.setSpacing(1);

        return label;
    }
}
