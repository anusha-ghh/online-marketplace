package stylize_gui_files;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class MainStyle extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

    }

    /**
     * Returns a scroll stage
     *
     * @param stage
     * @param scrollContent
     * @param backgroundColour
     * @return the styles label
     */
    public Stage scrollStage(Stage stage, VBox scrollContent, Color backgroundColour) {

        // Get screen size
        double screenWidth = Screen.getPrimary().getBounds().getWidth();
        double screenHeight = Screen.getPrimary().getBounds().getHeight();

        // Create ScrollPane
        ScrollPane scroll = new ScrollPane();
        scroll.setPrefViewportWidth(screenWidth);  // Only viewport size, doesn't resize content
        scroll.setPrefViewportHeight(screenHeight);
        scroll.setContent(scrollContent);

        // Keep content centered inside
        StackPane container = new StackPane(scrollContent);
        container.setAlignment(Pos.TOP_CENTER);

        // Place content inside scroll pane
        scroll.setContent(container);

        // Set scene with full screen size
        Scene scene = new Scene(scroll, screenWidth, screenHeight, backgroundColour);
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");

        return stage;
    }

    /**
     * Returns a blank label meant to be used as a seperator or to make white space.
     *
     * @param size The height of the label
     * @return a blank label
     */
    public Label getBlankLabel(int size) {
        Label seperator = new Label("");
        seperator.setPrefHeight(size);

        return seperator;
    }

    /**
     * Returns a blank label meant to be used as a seperator or to make white space.
     * @return a blank label
     */
    public Label getBlankWidth() {
        Label seperator = new Label("");
        seperator.setPrefWidth(25);

        return seperator;
    }

    /**
     * Returns a border label meant to be used as a seperator or to make white space.
     * @param size The weight of the label
     * @return a border label
     */
    public Label getBorderLabel(int size) {
        Label seperator = new Label("");
        seperator.setPrefWidth(size);

        return seperator;
    }

    /**
     * Returns a label after styling it like a title label
     * @param word the word on the label
     * @param maxWidth The maximum width of the label
     * @param fontSize The size of the font of the label
     * @return the styles label
     */
    public Label TitleLabelStyle(String word, int maxWidth, int fontSize) {

        // Declare variable
        Label newLabel = new Label(word);

        // Style label
        newLabel.setTextFill(Color.web(Colours.LIGHT_GREEN));
        newLabel.setAlignment(Pos.CENTER);
        newLabel.setMaxWidth(maxWidth);

        newLabel.setStyle("-fx-background-color: " + Colours.DARK_GREEN + ";-fx-background-radius: " + 12 + "px;");
        newLabel.setMinHeight(40);
        newLabel.setFont(new Font("Trebuchet MS", fontSize));

        // Return label
        return newLabel;
    }

    /**
     * Returns a button after styling it like a standard product button (text style, size, hover actions)
     *
     * @param word what text will show as the button
     * @return the styled standard product button
     */
    public Button ProductButtonStyle(String word) {

        Button uButton = new Button(word);

        // Alignment, size, text styling
        uButton.setAlignment(Pos.CENTER);
        uButton.setMaxWidth(120);
        uButton.setFont(new Font(15));
        uButton.setTextFill(Color.web(Colours.DARK_OLIVE));

        // Hover/idle actions
        uButton.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN + "; -fx-background-radius: " + 8 + "px");
        uButton.setOnMouseEntered(e -> uButton.setStyle("-fx-background-color: " + Colours.DARK_GREEN + "; -fx-background-radius: " + 8 + "px"));
        uButton.setOnMouseExited(e -> uButton.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN + "; -fx-background-radius: " + 8 + "px"));

        return uButton;
    }

    /**
     * Returns a button after styling it (text style, size, hover actions) like an enter button
     *
     * @return the styled enter button
     */
    public Button EnterButtonStyle() {

        // Create button object
        Button enter_button1 = new Button("Enter");

        // Alignment, width, text style
        enter_button1.setAlignment(Pos.CENTER);
        enter_button1.setMaxWidth(100);
        enter_button1.setTextFill(Color.web(Colours.LIGHT_GREEN));

        // Hover/Idle styles
        enter_button1.setStyle(Colours.IDLE_BUTTON_STYLE);
        enter_button1.setOnMouseEntered(e -> enter_button1.setStyle(Colours.HOVERED_BUTTON_STYLE));
        enter_button1.setOnMouseExited(e -> enter_button1.setStyle(Colours.IDLE_BUTTON_STYLE));

        // Return modified button object
        return enter_button1;
    }

    /**
     * Returns the standard visual format for menu buttons.
     *
     * @param word what to write in the label of the button
     * @return a pretty menu button
     */
    public Button MenuButtonVisualFormat(String word) {

        Button updatedButton = new Button("");
        Label t = new Label(word);

        // Make pretty
        t.setTextFill(Color.web(Colours.DARK_GREEN));
        t.setFont(Font.font("Trebuchet MS", FontWeight.NORMAL, 15));
        t.setMaxWidth(90);
        t.setPrefHeight(25);
        updatedButton.setGraphic(t);

        // Hover and idle actions
        updatedButton.setStyle(Colours.IDLE_MENU_STYLE);
        updatedButton.setOnMouseEntered(e -> updatedButton.setStyle(Colours.HOVERED_MENU_STYLE));
        updatedButton.setOnMouseExited(e -> updatedButton.setStyle(Colours.IDLE_MENU_STYLE));

        return updatedButton;
    }

    /**
     * Returns the standard visual format for menu buttons.
     *
     * @param word what to write in the label of the button
     * @return a pretty menu button
     */
    public MenuItem MenuItemVisual (String word) {

        MenuItem mItem = new MenuItem("");
        Label t = new Label(word);

        // Make pretty
        t.setTextFill(Color.web(Colours.DARK_GREEN));
        t.setFont(Font.font("Trebuchet MS", FontWeight.NORMAL, 15));
//        t.setMaxWidth(90);
//        t.setPrefHeight(25);
        mItem.setGraphic(t);

        // Hover and idle actions
        mItem.setStyle(Colours.IDLE_MENU_STYLE);
        mItem.setStyle("-fx-padding: 5px 10px;");

        mItem.setStyle("-fx-background-color: transparent; -fx-padding: 5px 10px; -fx-text-fill: #6b754a;");

        return mItem;
    }

    public MenuItem createRoundedMenuItem(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-padding: 10px 20px; -fx-text-fill: #6b754a;" +
                " -fx-background-color: transparent;");

        // Hover effects
        label.setOnMouseEntered(e -> label.setStyle("-fx-padding: " +
                "10px 20px; -fx-text-fill: #6b754a; -fx-background-color: #d3d8af; " +
                "-fx-background-radius: 20px;"));
        label.setOnMouseExited(e -> label.setStyle("-fx-padding: 10px 20px;" +
                " -fx-text-fill: #6b754a; -fx-background-color: transparent;"));

        CustomMenuItem customMenuItem = new CustomMenuItem(label, false); // false`prevents auto-hide on click
        return customMenuItem;
    }

    /**
     * Returns a styles HBox that is the menubar
     *
     * @param menu The unstyles menubar
     * @return the styled HBox
     */
    public HBox styleMenuBar(HBox menu) {

        // Create object
        HBox menuBar = new HBox();
        menuBar = menu;

        // Style menubar
        menuBar.setSpacing(0);
        menuBar.setStyle("-fx-background-color: " + Colours.WHITE + "; fx-background-radius: " + 12 + "px");
        menuBar.maxWidth(100);
        menuBar.setAlignment(Pos.CENTER);

        return menuBar;

    }
}
