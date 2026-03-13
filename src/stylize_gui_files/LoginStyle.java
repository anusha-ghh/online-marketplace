package stylize_gui_files;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeLineJoin;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Stylized login stuff.
 */
public class LoginStyle extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

    }

    /**
     * Returns a label after styling it like a login label
     * @param word the text on the label
     * @return the styled label
     */
    public Label LoginLabelStyle(String word) {

        // Declare variable
        Label newLabel = new Label(word);

        // Style label
        newLabel.setTextFill(Color.web(Colours.DARK_GREEN));
        newLabel.setAlignment(Pos.CENTER_LEFT);
        newLabel.setMaxWidth(200);

        // Return label
        return newLabel;
    }

    /**
     * Returns a stack of styled login panes
     * @param word the word on the pane (shape)
     * @return the styled stack
     */
    public StackPane LoginStackPanes (String word) {

        // rounded corners for the welcome bar
        Rectangle rectangle = new Rectangle(200,30);
        rectangle.setFill(Color.web(Colours.DARK_GREEN));
        rectangle.setStroke(Color.web(Colours.DARK_GREEN));
        rectangle.setStrokeWidth(20);
        rectangle.setStrokeLineJoin(StrokeLineJoin.ROUND);

        // creating a text object
        Text text = new Text(word);

        // Setting the stroke color
        text.setFont(Font.font("Trebuchet MS", FontWeight.BOLD, 20));
        text.setFill(Color.web(Colours.LIGHT_GREEN));

        StackPane pane = new StackPane (rectangle, text);
        return pane;
    }

    /**
     * Returns a button after styling it like a standard login button (text style, size, hover actions)
     * @param word The word that will show as the button
     * @return the styled standard login button
     */
    public Button LoginButtonStyle(String word) {

        Button uButton = new Button(word);

        // Alignment, size, text styling
        uButton.setAlignment(Pos.CENTER);
        uButton.setMaxWidth(Colours.setWidth);
        uButton.setFont(new Font(20));
        uButton.setTextFill(Color.web(Colours.LIGHT_GREEN));

        // Hover/idle actions
        uButton.setStyle(Colours.IDLE_BUTTON_STYLE);
        uButton.setOnMouseEntered(e -> uButton.setStyle(Colours.HOVERED_BUTTON_STYLE));
        uButton.setOnMouseExited(e -> uButton.setStyle(Colours.IDLE_BUTTON_STYLE));

        return uButton;
    }

    /**
     * Returns a button after styling it like a little login button (text style, size, hover actions)
     * @param text what text will show as the button
     * @return the styled little login button
     */
    public Button LittleLoginButtonStyle(String text) {

        Button little_button = new Button(text);

        // Text, alignment, size, background colour
        little_button.setTextFill(Color.web(Colours.DARK_GREEN));
        little_button.setAlignment(Pos.CENTER);
        little_button.setMaxWidth(200);
        little_button.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN);

        // Hover / idle visual
        little_button.setOnMouseEntered(e -> little_button.setTextFill(Color.web(Colours.DARKER_GREEN)));
        little_button.setOnMouseExited(e -> little_button.setTextFill(Color.web(Colours.DARK_GREEN)));

        // Return button object
        return little_button;
    }
}
