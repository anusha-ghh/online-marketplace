package gui_files;


// Gui import statements
import javafx.application.Application;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.scene.image.*;
import javafx.stage.Stage;
import javafx.event.*;
import javafx.scene.input.*;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import javafx.scene.shape.*;
import javafx.scene.text.*;
import javafx.scene.Group;

// Other import statements
import java.io.*;
import java.util.*;
import master_files.*;
import mini_files.*;
import stylize_gui_files.Colours;
import stylize_gui_files.MainStyle;

/**
 The Slideshow class manages all slideshows in the program; it creates and updates them as needed.
 Coded By: Anusha Ghosh
 Last Updated: June 13th, 2024
 */

public class Slideshow extends Application {

    private int currentImageIndex = 0;
    private final int numProductsShow = 8;

    // Arrays holding visuals for each "slide"
    private ImageView[] imageViews;
    private VBox[] productViews;

    // Arrays holding info for each visual
    private String[] productNames = {};
    private String[] images = {};

    // buttons
    Button[] productButtons;

    private HBox hBox;

    @Override
    public void start(Stage primaryStage) {
        // This is where you would initialize and show your primary stage
    }

    /**
     * Returns a set of slides that can be flipped through.
     * @param stage the base template for the next page
     * @param menu the menu for all pages (need to stay the same)
     * @param images the array of images (file names) to flip through
     * @param names the array of product id, to make into names to label each image
     * @return a StackPane that has all the images and buttons in a slideshow format
     */
    public StackPane slides(Stage stage, HBox menu, String[] images, String[] names) throws IOException {
        // Set fields
        this.images = images;
        this.productNames = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            Product prod = new Product(names[i]);
            productNames[i] = prod.getName();
        }

        // Initialize arrays
        int actualNumProducts = Math.min(numProductsShow, images.length);
        imageViews = new ImageView[actualNumProducts];
        productButtons = new Button[actualNumProducts];
        productViews = new VBox[actualNumProducts];

        hBox = new HBox(10); // 10 is the spacing between images

        MainStyle style = new MainStyle();

        // Make each slide
        for (int i = 0; i < actualNumProducts; i++) {
            final int index = i;

            // Image display
            imageViews[index] = new ImageView();
            imageViews[index].setFitWidth(150);
            imageViews[index].setFitHeight(150);

            // Make button and VBox
            productButtons[index] = style.ProductButtonStyle(productNames[index]);
            productViews[index] = new VBox(style.getBlankLabel(25), imageViews[index], style.getBlankLabel(15), productButtons[index]);

            // When button is clicked
            productButtons[index].setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    try {
                        Customer customer = new Customer(User.userName);
                        Product product = new Product(names[index]);
                        ProductPage.showProductDetails(stage, menu, product);
                        //stage.hide();
                    } catch (IOException ep) {
                        ep.printStackTrace();
                    }
                }
            });

            // Make prettier and align properly
            productViews[index].setStyle("-fx-background-color: " + Colours.DARK_GREEN + "; -fx-background-radius: " + 12 + "px");
            productViews[index].setAlignment(Pos.CENTER);
            productViews[index].setPrefWidth(170);
            productViews[index].setPrefHeight(250);

            hBox.getChildren().add(productViews[index]);
        }
        loadImages();

        // Next button
        Button nextButton = new Button(">");
        nextButton.setOnAction(event -> showNextImages());
        nextButton.setTranslateY(100);
        nextButton.setMaxWidth(120);
        nextButton.setFont(new Font(15));
        nextButton.setTextFill(Color.web(Colours.DARK_OLIVE));

        // Hover/idle actions
        nextButton.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN + "; -fx-background-radius: " + 8 + "px");
        nextButton.setOnMouseEntered(e -> nextButton.setStyle("-fx-background-color: " + Colours.DARK_GREEN + "; -fx-background-radius: " + 8 + "px"));
        nextButton.setOnMouseExited(e -> nextButton.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN + "; -fx-background-radius: " + 8 + "px"));

        // Previous button
        Button prevButton = new Button("<");
        prevButton.setOnAction(event -> showPreviousImages());
        prevButton.setTranslateY(100);
        prevButton.setMaxWidth(120);
        prevButton.setFont(new Font(15));
        prevButton.setTextFill(Color.web(Colours.DARK_OLIVE));

        // Hover/idle actions
        prevButton.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN + "; -fx-background-radius: " + 8 + "px");
        prevButton.setOnMouseEntered(e -> prevButton.setStyle("-fx-background-color: " + Colours.DARK_GREEN + "; -fx-background-radius: " + 8 + "px"));
        prevButton.setOnMouseExited(e -> prevButton.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN + "; -fx-background-radius: " + 8 + "px"));

        // Putting it all together
        HBox all = new HBox(10, prevButton, hBox, nextButton);

        // Moving the slides around
        StackPane root = new StackPane(all);
        root.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                // Right key pressed, show next images
                if (event.getCode() == KeyCode.RIGHT || event.getCode() == KeyCode.DOWN) {
                    showNextImages();
                    // Left key pressed, show previous images
                } else if (event.getCode() == KeyCode.LEFT || event.getCode() == KeyCode.UP) {
                    showPreviousImages();
                }
            }
        });

        // Return slideshow
        return root;
    } // end slides

    /**
     * Loads the initial images when the slideshow is shown; the first ones from the arrays given.
     */
    private void loadImages() {
        int actualNumProducts = Math.min(numProductsShow, images.length);

        // Go through each initial image
        for (int i = 0; i < actualNumProducts; i++) {
            // Set image
            int imageIndex = (currentImageIndex + i) % images.length;
            Image image = new Image(images[imageIndex]);
            imageViews[i].setImage(image);

            // Set product name
            productButtons[i].setText(productNames[imageIndex]);
        }
    } // end method loadImages

    /**
     * Loads the next set of images when the next button gets clicked.
     */
    private void showNextImages() {
        // Set index to call
        currentImageIndex = (currentImageIndex + numProductsShow) % images.length;
        updateVisibleImages();
    } // end method showNextImages

    /**
     * Loads the previous set of images when the previous button gets clicked.
     */
    private void showPreviousImages() {
        // Set index to call
        currentImageIndex = (currentImageIndex - numProductsShow + images.length) % images.length;
        updateVisibleImages();
    } // end method showPreviousImages

    /**
     * Updates the current set of shown images (is called when either button gets clicked)
     */
    private void updateVisibleImages() {
        int actualNumProducts = Math.min(numProductsShow, images.length);

        for (int i = 0; i < actualNumProducts; i++) {
            // Update image shown
            int imageIndex = (currentImageIndex + i) % images.length;
            Image image = new Image(images[imageIndex]);
            imageViews[i].setImage(image);

            // Update product name
            productButtons[i].setText(productNames[imageIndex]);
        }
    } // end method updateVisibleImages

    public static void main(String[] args) {
        launch(args);
    }
} // end class Slideshow
