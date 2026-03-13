package stylize_gui_files;

import javafx.scene.Scene;
import javafx.scene.text.Font;

public class Colours {

    // Colour hex codes
    public static final String DARK_GREEN = "#78825e", LIGHT_GREEN = "#ced8b2", DARKER_GREEN = "#006600", WHITE = "#FFFFFF", DARK_OLIVE = "#3F4432", BEIGE = "#DCC0A9", DARK_BROWN = "#725C3F", CREAM =
            "#F4E9DC", DARKER_BROWN = "#5C4033";

    // Button codes - hover
    public static String HOVERED_BUTTON_STYLE = "-fx-background-color: " + DARKER_GREEN + "; -fx-background-radius: " + 8 + "px";
    public static String IDLE_BUTTON_STYLE = "-fx-background-color: " + DARK_GREEN + "; -fx-border-radius: " + 8 + "px";

    // Button codes - menu
    public static final String HOVERED_MENU_STYLE = "-fx-background-color: " + LIGHT_GREEN + "; -fx-background-radius: " + 12 + "px";
    public static String IDLE_MENU_STYLE = "-fx-background-color: " + WHITE+ "; -fx-background-radius: " + 12 + "px";

    // Sizing
    public static int setWidth = 200;

    // Variables initialized for checkout/cart
    public static final String backgroundColor = "#d9dab0";
    public static final String borderColor = "#6d7051";
    public static final String buttonColor = "#6d7051";
    public static final String fontColor = "#6d7051";
    public static final Font font = new Font("Trebuchet MS", 16);

}
