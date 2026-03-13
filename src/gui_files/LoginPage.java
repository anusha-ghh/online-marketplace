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
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import master_files.Admin;
import master_files.Customer;
import master_files.Login;
import master_files.Seller;
import stylize_gui_files.Colours;
import stylize_gui_files.LoginStyle;
import stylize_gui_files.MainStyle;

import java.io.IOException;

public class LoginPage extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        loginPage(primaryStage, false);
    }

    /**
     * LoginPage logs in customer/seller/admin after they enter log in details and system verifies that they are valid.
     *
     * @param primaryStage the stage to show
     * @param invalid whether there needs to be an error message
     */
    public void loginPage(Stage primaryStage, boolean invalid) {

        // variables
        Label label, username, password, error;
        TextField user, pass;
        Button enter_button, sign_up_button;
        VBox vbox;
        Scene scene;

        LoginStyle style = new LoginStyle();
        MainStyle mainStyle = new MainStyle();

        // sizes to keep consistent
        int setWidth = 200;

        // customer label and text box
        username = style.LoginLabelStyle("Username");
        user = new TextField(" ");
        user.setMaxWidth(setWidth);

        // Password label and text box
        password = style.LoginLabelStyle("Password");
        pass = new TextField(" ");
        pass.setMaxWidth(setWidth);

        // Create a stack pane to hold the rectangle and text
        StackPane stackPane = style.LoginStackPanes("Welcome Back!");

        // Enter button details
        enter_button = mainStyle.EnterButtonStyle();

        // Enter SignUp button details
        sign_up_button = style.LittleLoginButtonStyle("Not a crafter yet? Sign up now.");

        // Handle invalid input
        if (invalid) {
            error = new Label("The username or password\n entered does not exist in our \nsystem. Please try different \ncredentials.");
            error.setTextFill(Color.web(Colours.DARK_GREEN));
            error.setMaxWidth(200);
            error.setMaxHeight(100);
            vbox = new VBox(new Group(stackPane), username, user, password, pass, error, sign_up_button, enter_button);
        }

        // Leave label blank
        else {
            vbox = new VBox(new Group(stackPane), username, user, password, pass, sign_up_button, enter_button);
        }

        // Create and style VBox
        vbox.setSpacing(10);
        vbox.setStyle("-fx-background-color: " + Colours.LIGHT_GREEN);
        vbox.setAlignment(Pos.CENTER);

        scene = new Scene(vbox, 500, 400);

        // Set and modify primaryStage
        primaryStage.setScene(scene);
        //primaryStage.setFullScreen(true);
        primaryStage.setMaximized(true); // MODIFIED
        primaryStage.setFullScreenExitHint("");
        primaryStage.show();

        // What happens when "Sign Up" button is clicked
        sign_up_button.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                // sign up page
                SignUp next = new SignUp();
                next.start(primaryStage);
            }
        });


        // What happens when "Enter" button is clicked
        enter_button.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                try {
                    // Verify credentials
                    primaryStage.hide();
                    enterButtonAction(e, user, pass, primaryStage);
                } catch (IOException ioException) {
                    ioException.printStackTrace();
                }
            }
        });
    } // end method loginPage

    /**
     * The EnterButtonAction methods executes what must occur following the
     * click of the "Enter" button; it checks if the typed credentials are
     * valid and continues accordingly.
     *
     * @param e the needed ActionEvent block to do things when the button is clicked
     * @param user the username typed in the text field
     * @param pass the password typed in the text field
     * @param primaryStage the stage needed as a parameter to call a different page
     */
    public void enterButtonAction(ActionEvent e, TextField user, TextField pass, Stage primaryStage) throws IOException {

        // Initialize variables
        Login login = new Login();
        boolean exist;
        String type;

        // Check if user exists
        exist = login.doesUserExist(user.getText(), pass.getText());

        // If user exists
        if (exist) {
            type = login.getUserType();
            primaryStage.hide();

            // Login customer
            if (type.equalsIgnoreCase("customer")) {
                Customer ctomer = login.loginCustomer();
                CustomerHomePage homePage = new CustomerHomePage();
                homePage.homePage(primaryStage, ctomer);
            }

            // Login seller
            else if (type.equalsIgnoreCase("seller")) {
                Seller sell = login.loginSeller();

//                SellerInterface si = new SellerInterface();
//                si.start(primaryStage);
            }

            // Login admin
            else if (type.equalsIgnoreCase("admin")) {
                Admin admin = login.loginAdmin();

//                AdminInterface adi = new AdminInterface();
//                adi.start(primaryStage);
            }
        }

        // If user does not exist
        else {
            loginPage(primaryStage, true);
        }
    } // end method enterButtonAction

}
