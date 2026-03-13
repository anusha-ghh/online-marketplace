package stylize_gui_files;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class CheckoutStyle extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

    }

    /**
     * Returns a button after styling it like a standard checkout button (text style, size, hover actions)
     * @param word what text will show as the button
     * @return the styled standard checkout button
     */
    public static Button CheckoutButtonStyle(String word) {

        Button uButton = new Button(word);

        // Alignment, size, text styling
        uButton.setAlignment(Pos.CENTER);
        uButton.setMaxWidth(Colours.setWidth);
        uButton.setFont(new Font(15));
        uButton.setTextFill(Color.web(Colours.LIGHT_GREEN));

        // Hover/idle actions
        uButton.setStyle(Colours.IDLE_BUTTON_STYLE);
        uButton.setOnMouseEntered(e -> uButton.setStyle(Colours.HOVERED_BUTTON_STYLE));
        uButton.setOnMouseExited(e -> uButton.setStyle(Colours.IDLE_BUTTON_STYLE));

        return uButton;
    }

    /**
     * Displays, creates, and styles the section label
     * @param text The text in the label
     * @return The label
     */
    public Label createSectionLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        label.setStyle("-fx-text-fill: " + Colours.fontColor + ";");
        return label;
    }
}
