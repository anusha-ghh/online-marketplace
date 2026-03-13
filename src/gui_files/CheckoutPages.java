package gui_files;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import master_files.Customer;
import master_files.User;
import mini_files.Checkout;
import mini_files.ShoppingCart;

import stylize_gui_files.CheckoutStyle;
import stylize_gui_files.MainStyle;

import java.io.IOException;

public class CheckoutPages extends Application {

    private Scene mainScene;
    private Scene inYourBagScene;
    private Scene checkoutScene;
    private final String backgroundColor = "#d9dab0";
    private final String borderColor = "#6d7051";
    private final String buttonColor = "#6d7051";
    private final String fontColor = "#6d7051";
    private final Font font = new Font("Trebuchet MS", 16);

    @Override
    public void start(Stage primaryStage) throws Exception {
    }

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Shows the cart page
     * @param primaryStage the stage to show
     */
    public void Cart(Stage primaryStage) throws IOException {
        Customer customer = new Customer(User.userName);
        primaryStage.setFullScreen(true);
        Checkout check = new Checkout();
        mainScene = createMainScene(primaryStage);
        inYourBagScene = createInYourBagScene(primaryStage, customer, check);
        checkoutScene = checkoutCompletedScene(primaryStage);

        primaryStage.setScene(mainScene);
        primaryStage.show();
    }

    /**
     * Creates the scene for the delivery and payment option
     * @param primaryStage the stage to show
     */
    private Scene createMainScene(Stage primaryStage) throws IOException {
        CheckoutStyle style = new CheckoutStyle();
        Customer customer = new Customer(User.userName);

        // Delivery Options
        VBox deliveryOptions = createDeliveryOptions(customer);

        // Payment Options
        VBox paymentOptions = createPaymentOptions(customer);

        // Main Layout
        HBox mainLayout = new HBox(10);
        mainLayout.setPadding(new Insets(20));
        mainLayout.getChildren().addAll(deliveryOptions, paymentOptions);
        HBox.setHgrow(deliveryOptions, Priority.ALWAYS);
        HBox.setHgrow(paymentOptions, Priority.ALWAYS);

        // View Bag Button
        Button viewBagButton = style.CheckoutButtonStyle("VIEW IN YOUR BAG");
        viewBagButton.setStyle("-fx-background-color: " + buttonColor + "; -fx-text-fill: white;");
        viewBagButton.setOnAction(e -> primaryStage.setScene(inYourBagScene));

        VBox mainContainer = new VBox(10);
        mainContainer.getChildren().addAll(mainLayout, viewBagButton);
        mainContainer.setAlignment(Pos.CENTER);

        return new Scene(mainContainer, 900, 600);
    }

    /**
     * Displays and styles the confirm checkout section
     * @param primaryStage The stage to see
     * @param customer the customer object
     * @param checkout The checkout object
     * @return The scene of the section
     */
    public Scene createInYourBagScene(Stage primaryStage, Customer customer, Checkout checkout) {
        //Styling and initializing the inYourBag object
        VBox inYourBag = new VBox(10);
        inYourBag.setPadding(new Insets(20));
        inYourBag.setStyle("-fx-background-color: " + backgroundColor + "; -fx-border-color: " + borderColor + "; -fx-border-width: 1;");

        CheckoutStyle checkoutStyle = new CheckoutStyle();

        //Initializing the label
        Label inYourBagLabel = checkoutStyle.createSectionLabel("Confirm Checkout");
        Label subtotalLabel = checkoutStyle.createSectionLabel("Subtotal");

        //Styling the label for cartSummary
        ShoppingCart shoppingCart = new ShoppingCart();
        Label cartSummary = new Label("checkout.displayCartSummary(shoppingCart)");
        subtotalLabel.setFont(font);
        subtotalLabel.setStyle("-fx-text-fill: " + fontColor + ";");

        //Styling the back button
        Button backButton = new Button("CHECKOUT");
        backButton.setStyle("-fx-background-color: " + buttonColor + "; -fx-text-fill: white;");
        backButton.setOnAction(e -> primaryStage.setScene(mainScene));

        //style the confirm button
        Button confirmButton = new Button("CONFIRM");
        confirmButton.setStyle("-fx-background-color: " + buttonColor + "; -fx-text-fill: white;");
        confirmButton.setOnAction(e -> primaryStage.setScene(checkoutCompletedScene(primaryStage)));

        //Style the button box
        HBox buttonBox = new HBox(10, backButton, confirmButton);
        buttonBox.setAlignment(Pos.CENTER);

        inYourBag.getChildren().addAll(inYourBagLabel, cartSummary, buttonBox);
        inYourBag.setAlignment(Pos.CENTER);

        return new Scene(inYourBag, 900, 600);
    }

    /**
     * Displays and styles the confirm and completed checkout section
     * @param primaryStage The stage to see
     * @return The scene of the section
     */
    public Scene checkoutCompletedScene(Stage primaryStage) {
        VBox completedBox = new VBox(20);
        completedBox.setAlignment(Pos.CENTER);
        completedBox.setPadding(new Insets(20));
        completedBox.setStyle("-fx-background-color: " + backgroundColor + ";");

        //Style the completedLabel label
        Label completedLabel = new Label("Checkout Completed Successfully");
        completedLabel.setFont(font);
        completedLabel.setStyle("-fx-text-fill: " + fontColor + ";");

        completedBox.getChildren().add(completedLabel);
        return new Scene(completedBox, 900, 600);
    }

    /**
     * Displays the error popu up
     * @param primaryStage The stage to show
     * @param errorMessage The message of the error
     */
    private void showErrorPopup(Stage primaryStage, String errorMessage) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.initOwner(primaryStage);
        dialog.setTitle("Error");

        //Initializng and styling the dialog and message label
        VBox dialogVBox = new VBox(20);
        dialogVBox.setAlignment(Pos.CENTER);
        dialogVBox.setPadding(new Insets(20));
        Label message = new Label(errorMessage);
        message.setFont(font);
        message.setStyle("-fx-text-fill: " + fontColor + ";");

        //Styling the closing button
        Button closeButton = new Button("Close");
        closeButton.setStyle("-fx-background-color: " + buttonColor + "; -fx-text-fill: white;");
        closeButton.setOnAction(e -> dialog.close());

        //Setting
        dialogVBox.getChildren().addAll(message, closeButton);
        dialog.getDialogPane().setContent(dialogVBox);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);

        dialog.show();
    }

    /**
     * Displays and styles the delivery section of the page
     * @param customer the customer object
     */
    private VBox createDeliveryOptions(Customer customer) {
        CheckoutStyle style = new CheckoutStyle();
        VBox deliveryOptions = new VBox(10);
        deliveryOptions.setPadding(new Insets(20));
        deliveryOptions.setStyle("-fx-background-color: " + backgroundColor + "; -fx-border-color: " + borderColor + "; -fx-border-width: 1;");

        //Label initialization
        Label deliveryLabel = style.createSectionLabel("1. DELIVERY OPTIONS");

        //Styling the togglebroup object
        ToggleGroup deliveryGroup = new ToggleGroup();
        RadioButton homeOffice = new RadioButton("Premium (Express)");
        homeOffice.setToggleGroup(deliveryGroup);
        homeOffice.setSelected(true);
        homeOffice.setFont(font);
        homeOffice.setStyle("-fx-text-fill: " + fontColor + ";");

        //Styling the radiobutton object
        RadioButton apoFpo = new RadioButton("Regular");
        apoFpo.setToggleGroup(deliveryGroup);
        apoFpo.setFont(font);
        apoFpo.setStyle("-fx-text-fill: " + fontColor + ";");

        //Styling the gridpane object
        GridPane deliveryForm = new GridPane();
        deliveryForm.setHgap(10);
        deliveryForm.setVgap(10);

        //Establishing textfields for the data
        TextField firstName = new TextField();
        firstName.setPromptText("First Name");
        TextField lastName = new TextField();
        lastName.setPromptText("Last Name");

        TextField houseNum = new TextField();
        houseNum.setPromptText("Apartment/House #");
        TextField address = new TextField();
        address.setPromptText("Street address");
        TextField province = new TextField();
        province.setPromptText("Province/State/Territory");
        TextField country = new TextField();
        country.setPromptText("Country");
        TextField postalCode = new TextField();
        postalCode.setPromptText("Postal code");

        //Adding the information to the delivery form
        deliveryForm.add(firstName, 0, 0);
        deliveryForm.add(lastName, 1, 0);
        deliveryForm.add(houseNum, 0, 2);
        deliveryForm.add(address, 1, 2);
        deliveryForm.add(province, 0, 3);
        deliveryForm.add(country, 1, 3);
        deliveryForm.add(postalCode, 0, 4, 2, 1);

        //Styling the save and continue button
        Button saveContinue = style.CheckoutButtonStyle("SAVE & CONTINUE");
        saveContinue.setStyle("-fx-background-color: " + buttonColor + "; -fx-text-fill: white;");
        deliveryOptions.getChildren().addAll(deliveryLabel, homeOffice, apoFpo, deliveryForm, saveContinue);
        return deliveryOptions;
    }

    /**
     * Displays and styles the payment section of the page
     * @param customer the customer object
     */
    private VBox createPaymentOptions(Customer customer) {
        CheckoutStyle style = new CheckoutStyle();

        VBox paymentOptions = new VBox(10);
        paymentOptions.setPadding(new Insets(20));
        paymentOptions.setStyle("-fx-background-color: " + backgroundColor + "; -fx-border-color: " + borderColor + "; -fx-border-width: 1;");

        // initializing label
        Label paymentLabel = style.createSectionLabel("2. PAYMENT");

        // payment fields
        TextField cardType = new TextField();
        cardType.setPromptText("Card Type");
        TextField nameOnCard = new TextField();
        nameOnCard.setPromptText("Name on card");
        TextField cardNumber = new TextField();
        cardNumber.setPromptText("Card number");
        TextField cvc = new TextField();
        cvc.setPromptText("CVC");

        Button enterButton = CheckoutStyle.CheckoutButtonStyle("ENTER");
        enterButton.setStyle("-fx-background-color: " + buttonColor + "; -fx-text-fill: white;");

        paymentOptions.getChildren().addAll(paymentLabel, cardType, nameOnCard, cardNumber, cvc, enterButton);
        return paymentOptions;
    }
}
