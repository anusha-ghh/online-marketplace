package gui_files;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import master_files.Customer;
import master_files.User;
import stylize_gui_files.MainStyle;

import java.io.IOException;

public class CustomerInterface extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {

    }
    /**
     * Returns a search bar: textfield and magnifying glass icon button.
     * @return a search bar hbox
     */
    public HBox SearchBar() {

        // Image
        Image search_Icon = new Image("miscl_images/SearchBar.png");
        ImageView search_View = new ImageView(search_Icon);
        search_View.setFitHeight(35);
        search_View.setPreserveRatio(true);

        // Text field
        TextField search_Field = new TextField(" ");
        search_Field.setMaxWidth(200);
        search_Field.setPrefHeight(35);

        // Putting it all together
        HBox search_Full = new HBox();
        search_Full.getChildren().addAll(search_Field, search_View);
        search_Full.setSpacing(1);

        return search_Full;
    }


    /**
     * Returns a menubar in the form of a HBox with the search field and respective customer menu items (home, sellers, help, myCafe: account, followed sellers, cart)
     * @param primaryStage the stage to show
     * @return an HBox that is the menuBar
     */
    public HBox getMenuBar(Stage primaryStage) throws IOException {
        // Declare variables
        Button home, sellers, help;
        MainStyle style = new MainStyle();
        MenuItem account, followedSellers, cart;

        // Blank
        Label blank = new Label("");
        blank.setPrefHeight(25);

        // Enter button details
        home = style.MenuButtonVisualFormat(" Home ");
        sellers = style.MenuButtonVisualFormat(" Sellers ");
        help = style.MenuButtonVisualFormat(" Help ");

        // My Cafe menu
        MenuBar my = new MenuBar();
        Menu myCafe = new Menu(" My Cafe ");
        my.getMenus().add(myCafe);

        // Dropdown menus
        //account = new MenuItem(" Account ");
//        account = style.MenuItemVisual(" Account ");
//        followedSellers = style.MenuItemVisual(" Followed Sellers ");
//        cart = style.MenuItemVisual(" Cart ");
        account = style. createRoundedMenuItem(" Account");
        followedSellers = style.createRoundedMenuItem(" Followed Sellers ");
        cart = style.createRoundedMenuItem(" Cart ");

        myCafe.getItems().addAll(account, followedSellers, cart);

        // Putting it all together
        HBox menuBar = new HBox();
        menuBar.getChildren().addAll(home, sellers, help, SearchBar(), my);
        menuBar = style.styleMenuBar(menuBar);

        // get customer
        Customer customer = new Customer(User.userName);

        // Set button actions using methods
        setHomeButtonAction(home, primaryStage, customer);
        setSellersButtonAction(sellers, primaryStage, customer, menuBar);
        setHelpButtonAction(help, primaryStage, menuBar);
        setAccountButtonAction(account, primaryStage, customer);
        setFollowedSellersButtonAction(followedSellers, primaryStage, customer, menuBar);
        setCartButtonAction(cart, primaryStage, customer);

        return menuBar;
    } //end method getMenuBar

    /**
     * A method that sets the action of the home button
     * @param home The button
     * @param primaryStage The stage to work with
     */
    private void setHomeButtonAction(Button home, Stage primaryStage, Customer customer) {
        home.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                try {
                    CustomerHomePage customerHomePage = new CustomerHomePage();
                    customerHomePage.homePage(primaryStage, customer);
                } catch (IOException ioException) {
                    ioException.printStackTrace();
                }
            }
        });
    } //end method setHomeButtonAction

    /**
     * A method that sets the action of the sellers button
     * @param sellers The button
     * @param primaryStage The stage to work with
     * @param customer The customer obeject
     * @param menuBar The menu bar to be used
     */
    private void setSellersButtonAction(Button sellers, Stage primaryStage, Customer customer, HBox menuBar) {
        sellers.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
//                try {
//                    primaryStage.hide();
//                    AdminInterface.SellersPage(primaryStage, customer.getUsername(), false, menuBar);
//                } catch (IOException ioException) {
//                    ioException.printStackTrace();
//                }
            }
        });
    } //end method setSellersButtonAction

    /**
     * A method that sets the action of the help button
     * @param help The button
     * @param primaryStage The stage to work with
     * @param menuBar The menu bar to be used
     */
    private void setHelpButtonAction(Button help, Stage primaryStage, HBox menuBar) {
//        help.setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent e) {
//                primaryStage.hide();
//                AdminInterface.ContactPage(primaryStage, menuBar);
//            }
//        });
    } //end method setHelpButtonAction

    /**
     * A method that sets the action of the account button
     * @param account The menuItem object
     * @param primaryStage The stage to work with
     * @param customer The customer object
     */
    private void setAccountButtonAction(MenuItem account, Stage primaryStage, Customer customer) {
//        account.setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent e) {
//                try {
//                    primaryStage.hide();
//                    CustomerAccount(primaryStage, customer);
//                } catch (IOException ioException) {
//                    ioException.printStackTrace();
//                }
//            }
//        });
    } //end method setAccountButtonAction

    /**
     * A method that sets the action of the followedSellers button
     * @param followedSellers The menuItem object
     * @param primaryStage The stage to work with
     * @param customer The customer obeject
     * @param menuBar The menu bar to be used
     */
    private void setFollowedSellersButtonAction(MenuItem followedSellers, Stage primaryStage, Customer customer, HBox menuBar) {
//        followedSellers.setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent e) {
//                try {
//                    primaryStage.hide();
//                    AdminInterface.SellersPage(primaryStage, customer.getUsername(), true, menuBar);
//                } catch (IOException ioException) {
//                    ioException.printStackTrace();
//                }
//            }
//        });
    } //end method setFollowedSellersButtonAction

    /**
     * A method that sets the action of the cart button
     * @param cart The menuItem object
     * @param primaryStage The stage to work with
     * @param customer The customer obeject
     */
    private void setCartButtonAction(MenuItem cart, Stage primaryStage, Customer customer) {
//        cart.setOnAction(new EventHandler<ActionEvent>() {
//            @Override
//            public void handle(ActionEvent e) {
//                try {
//                    primaryStage.hide();
//                    Cart(primaryStage, customer);
//                } catch (IOException ioException) {
//                    ioException.printStackTrace();
//                }
//            }
//        });
    } //end method setCartButtonAction

}
