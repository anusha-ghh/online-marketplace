package gui_files;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import master_files.Admin;
import master_files.Customer;
import master_files.Product;
import master_files.Seller;
import stylize_gui_files.Colours;
import stylize_gui_files.HomePageStyle;
import stylize_gui_files.LoginStyle;
import stylize_gui_files.MainStyle;

import java.io.IOException;
import java.util.ArrayList;

public class CustomerHomePage extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
    }

    /**
     * Shows the customer  homepage
     *
     * @param primaryStage the stage to show
     * @param customer object
     */
    public void homePage (Stage primaryStage, Customer customer) throws IOException {

        // Create objects
        MainStyle style = new MainStyle();
        Slideshow show = new Slideshow();
        HBox menu;

        // Seperator
        Label betweenTitleAndSlides = new Label();
        betweenTitleAndSlides.setPrefHeight(20);

        CustomerInterface ci = new CustomerInterface();
        menu = ci.getMenuBar(primaryStage);

        HBox slides = new HBox();
        slides.getChildren().addAll(style.getBlankLabel(25), getSlideshows(customer, menu, primaryStage), style.getBlankLabel(25));


        // Add all to VBox
        VBox vBox = new VBox(style.getBlankLabel(25), menu, style.getBlankLabel(25), betweenTitleAndSlides, slides);
        vBox.getChildren().addAll();
        vBox.setAlignment(Pos.CENTER);

        // Background
        vBox.setStyle("-fx-background-colour:" + Colours.DARK_GREEN);
        vBox.setPadding(new Insets(0,20,20,20));

        // PrimaryStage
        primaryStage = style.scrollStage(primaryStage, vBox, Color.web(Colours.WHITE));
        primaryStage.setFullScreen(true);
        primaryStage.setFullScreenExitHint("");
        primaryStage.show();
    } // end method homePage

    /**
     * Returns all the slideshows for either the customer or seller homepage.
     *
     * @param customer object
     * @param menuBar the menu to show on the product pages when any slide is clicked
     * @param stage the stage to show
     * @return a VBox that has all the slideshows for the respective homepage
     */
    public VBox getSlideshows(Customer customer, HBox menuBar, Stage stage) throws IOException {

        // Create objects
        HomePageStyle style = new HomePageStyle();
        MainStyle mainStyle = new MainStyle();
        Slideshow show = new Slideshow();
        Admin ad = new Admin();

        // fx
        VBox allSlides = new VBox(25);
        Label recommend, pop, rated, favourited, history;
        ArrayList<Product> rate = ad.sortProductsBubble(false);
        ArrayList <Product> popular = ad.sortProductsBubble(true);

        // Popular Products
        popular.subList(10, rate.size()).clear();
        StackPane popularProducts = MakeSlideshow(popular, stage, menuBar);

        // Highest Rated
        rate.subList(10, rate.size()).clear();
        StackPane highestRated = MakeSlideshow(rate, stage, menuBar);

        // Recommended
        if (!customer.recommendedProducts().isEmpty()) {
            recommend = style.HomePageLabelStyle("For You");
            StackPane recommendedSlideshow = MakeSlideshow(customer.recommendedProducts(), stage, menuBar);
            // Add all to VBox
            allSlides.getChildren().addAll(recommend, recommendedSlideshow);
        }

        pop = style.HomePageLabelStyle("Popular");
        rated = style.HomePageLabelStyle("Highest Rated");

        // Add all to VBox
        allSlides.getChildren().addAll(pop, popularProducts, rated, highestRated);

        // Favourites
        if (!customer.getFavourites().isEmpty()) {
            favourited = style.HomePageLabelStyle("Favourites");
            StackPane favourites = MakeSlideshow(customer.getFavourites(), stage, menuBar);
            // Add all to VBox
            allSlides.getChildren().addAll(favourited, favourites);
        }

        // Viewing History
        if (!customer.getViewingHistory().isEmpty()) {
            history = style.HomePageLabelStyle("Recently Viewed");
            StackPane viewingHistory = MakeSlideshow(customer.getViewingHistory(), stage, menuBar);
            allSlides.getChildren().addAll(history, viewingHistory);
        }

        allSlides.setPadding(new Insets(0,0,5,60));

        return allSlides;

    } // end method getSlideShows

    /**
     * Based on array given, returns a set of slides that can be flipped through
     * @param reference the products array to make into a slideshow
     * @param stage the stage to pass as a parameter if any slideshow buttons clicked
     * @return a StackPane that has all the images and buttons in a slideshow format
     */
    public static StackPane MakeSlideshow(ArrayList<Product> reference, Stage stage, HBox menuBar) throws IOException {

        Slideshow show = new Slideshow();

        // Initialize variables
        Product[] fav = new Product[reference.size()];
        reference.toArray(fav);
        int size = fav.length;
        String[] prodNames = new String[size];
        String[] imgNames = new String[size];
        Product prod;

        // Get names and images of all products
        for (int i = 0; i<prodNames.length; i++) {
            prod = fav[i];
            //prodNames[i] = prod.getName();
            prodNames[i] = prod.getID();
            imgNames[i] = prod.getImagePath();
            try {
                Image img = new Image(imgNames[i]);
            } catch (IllegalArgumentException e) {
                System.out.println("Error loading image url: " + imgNames[i]);
            }
        }

        StackPane slide = show.slides(stage, menuBar, imgNames, prodNames);

        // Make slideshow
        return slide;
    }

}
