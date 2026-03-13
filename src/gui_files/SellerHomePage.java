package gui_files;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import master_files.Customer;
import master_files.Seller;
import stylize_gui_files.MainStyle;

import java.io.IOException;

public class SellerHomePage extends Application {

    // hold onto seller obj
    private Seller seller;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        
    }

    /**
     * Shows the seller homepage
     * @param primaryStage the stage to show
     * @param username the user  to tailor the homepage to
     */
    public void homePage (Stage primaryStage, String username) throws IOException {

//        // Create objects
//        MainStyle style = new MainStyle();
//        Slideshow show = new Slideshow();
//        HBox menu;
//
//        // Seperator
//        Label betweenTitleAndSlides = new Label();
//        betweenTitleAndSlides.setPrefHeight(20);
//
//        // set field and seller
//        this.seller = new Seller(username);
//        SellerInterface si = new SellerInterface();
//        menu = si.getMenuBar(primaryStage, seller);
//
//
//        HBox slides = new HBox();
//        slides.getChildren().addAll(style.getBlankLabel(25), getSlideshows(customer, username, menu, primaryStage), style.getBlankLabel(25));
//
//
//        // Add all to VBox
//        VBox vBox = new VBox(style.getBlankLabel(25), menu, style.getBlankLabel(25), betweenTitleAndSlides, slides);
//        vBox.getChildren().addAll();
//        vBox.setAlignment(Pos.CENTER);
//        vBox.setMinWidth(2000);
//
//        // Background
//        vBox.setStyle("-fx-background-colour:" + style.getDARK_GREEN());
//
//        // PrimaryStage
//        primaryStage = style.scrollStage(primaryStage, vBox, Color.web(style.getWHITE()));
//        primaryStage.setFullScreen(true);
//        primaryStage.setFullScreenExitHint("");
//        primaryStage.show();
    }
}
