package gui_files;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import stylize_gui_files.*;

import java.io.IOException;

public class SignUp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Displays two options: customer or seller, then transfers user to respective sign up page.
     * @param primaryStage the stage to show (inherited from superclass)
     */
    @Override
    public void start(Stage primaryStage) {

        // Variable declarations
        Button customer, seller;
        VBox vbox;
        Scene scene;

        // Make a style object
        LoginStyle style = new LoginStyle();

        // Customer button
        customer = style.LoginButtonStyle("Customer");

        // Seller Button
        seller = style.LoginButtonStyle("Seller");

        // What happens when "Customer" button is clicked
        customer.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                primaryStage.hide();
                CustomerSignUp(primaryStage, false);
            }
        });

        // What happens when "Seller" button is clicked
        seller.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                primaryStage.hide();
                //SellerSignUp(primaryStage, false);
            }
        });

        // Create VBox of buttons
        vbox = new VBox(customer, seller);
        vbox.setSpacing(10);
        vbox.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN);
        vbox.setAlignment(Pos.CENTER);

        // Set scene
        scene = new Scene(vbox, 500, 400);

        // Show stage
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * The CustomerSignUp method signs up a customer
     * @param primaryStage the stage to show
     * @param invalid if when it is called, it is because the credentials entered were invalid
     */
    public static void CustomerSignUp (Stage primaryStage, boolean invalid) {

        // Make variables
        Label welcome_back, username, password, email, realName, error;
        TextField user, name, mail, pass;
        Button enter_button1, google;
        VBox vbox;
        Scene scene;

        // Make style method
        LoginStyle makeStyle = new LoginStyle();

        // Declare sizes to keep consistent
        int setWidth = 200;

        // Username label and text box
        username = makeStyle.LoginLabelStyle("Username");
        user = new TextField(" ");
        user.setMaxWidth(setWidth);

        // Name label and text box
        realName = makeStyle.LoginLabelStyle("Name");
        name = new TextField(" ");
        name.setMaxWidth(setWidth);

        // Email label and text box
        email = makeStyle.LoginLabelStyle("Email");
        mail = new TextField(" ");
        mail.setMaxWidth(setWidth);

        // Password label and text box
        password = makeStyle.LoginLabelStyle("Password");
        pass = new TextField(" ");
        pass.setMaxWidth(setWidth);

        //Create a stack pane to hold the rectangle and text
        StackPane stackPane1 = makeStyle.LoginStackPanes("Sign Up!");

        // Enter button details
        MainStyle style = new MainStyle();
        enter_button1 = style.EnterButtonStyle();

        // What happens when "Enter" button is clicked
        enter_button1.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
//                try {
//                    CustomerEnterButtonAction(e, user, name, mail, pass, primaryStage);
//                } catch (IOException ioException) {
//                    ioException.printStackTrace();
//                }
            }
        });

        // Handle invalid input
        if (invalid) {
            // Show error message
            error = new Label("That username already exists \nin our system. Please try a \ndifferent one.");
            error.setMaxWidth(200);
            error.setMaxHeight(100);
            vbox = new VBox(new Group(stackPane1), username, user, error, realName, name, email, mail, password, pass, enter_button1);
        }

        // Leave label blank
        else {
            vbox = new VBox(new Group(stackPane1), username, user, realName, name, email, mail, password, pass, enter_button1);
        }

        // Make VBox that shows all elements
        vbox.setSpacing(10);
        vbox.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN);
        vbox.setAlignment(Pos.CENTER);

        // Set scene
        scene = new Scene(vbox, 500, 400);

        // Show stage
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(true);
        primaryStage.setFullScreenExitHint("");
        primaryStage.show();
    } // end method CustomerSignUp

}
