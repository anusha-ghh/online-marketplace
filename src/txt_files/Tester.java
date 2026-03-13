package txt_files;

import gui_files.CustomerHomePage;
import gui_files.CustomerInterface;
import gui_files.Slideshow;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import master_files.Customer;
import master_files.Product;
import master_files.Seller;
import master_files.User;
import mini_files.Review;
import stylize_gui_files.CheckoutStyle;
import stylize_gui_files.Colours;
import stylize_gui_files.LoginStyle;
import stylize_gui_files.MainStyle;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Tester extends Application {


    /**
     * Shows a single product page.
     * @param stage the stage to show
     * @param menu the menu bar to show on the page (customer/seller)
     * @param product the product's page to show
     */
    public static void showProductDetails (Stage stage, HBox menu, Product product) throws IOException {

        LoginStyle style = new LoginStyle();
        MainStyle mainStyle = new MainStyle();

        double ratio = 3;

        // TODO
        // add side/alternate view imges to this later
        Label besideImg = new Label("");
        besideImg.setMinWidth(50*ratio);
        besideImg.setMinHeight(250*ratio);

        // product image
        Image defaultImg = new Image(product.getImagePath());
        ImageView prof = new ImageView(defaultImg);
        prof.setPreserveRatio(true);
        prof.setFitWidth(160*ratio);

        // product desc
        Label name = new Label (product.getName());
        name.setFont(Font.font("Verdana", FontWeight.BOLD, 15*ratio));
        name.setTextFill(Color.web("#556B4B"));
        Label productCost = new Label ("$" + product.getPrice() + "CAD");
        productCost.setFont(Font.font("Verdana", 15*ratio));
        Label rating = new Label ("Average Rating: " + Review.getAverageRating(product.getName()));
        productCost.setFont(Font.font("Verdana", 10*ratio));
        Label productDescription = new Label (product.getDescription());
        productCost.setFont(Font.font("Verdana", 10*ratio));

        // seller button
        Button sell = CheckoutStyle.CheckoutButtonStyle(product.getSeller());
        // SELLER BUTTON ACTION HERE

        // Label and button HBoxes
        Label stock = new Label ("Stock: " + product.getStock());
        Button favourite = CheckoutStyle.CheckoutButtonStyle("Add to Favourites");
        Button cart = CheckoutStyle.CheckoutButtonStyle("Add to Cart");
        HBox prod = new HBox (5, favourite, cart);

        // Full product written stuff
        VBox productDesc = new VBox(5, sell, name, productCost, rating, productDescription, stock, prod);

        // HBox to tie image and productDesc in together
        HBox imageAndDesc = new HBox (10, prof, productDesc);
        imageAndDesc.setMaxWidth(2000);
        imageAndDesc.setAlignment(Pos.CENTER);

        // Slideshows
        Slideshow slide = new Slideshow();

        // Similar
        CustomerInterface ci = new CustomerInterface();
        Label similar = mainStyle.TitleLabelStyle("Similar Products", 300, 23);

        // TODO
//        // for now, it only works customer, but can make work for seller also
//        if (User.userType.equals("Customer")) {
//            Customer customer = new Customer(User.userName);
//            customer.addToViewingHistory(product);
//        }
//
//        else {
//            Seller seller = new Seller(User.userName);
//        }
//        Customer customer = new Customer(User.userName);
        StackPane similarProducts = CustomerHomePage.MakeSlideshow(product.getSimilarProducts(), stage, ci.getMenuBar(stage));

        // Make prettier
        VBox sim = new VBox(15, mainStyle.getBorderLabel(15), similar, similarProducts);
        sim.setMaxWidth(1200);
        sim.setAlignment(Pos.CENTER);

        // visual - all reviews
        String reviews = Review.getReviewsProduct(product.getName());
        Label review_show = mainStyle.TitleLabelStyle(reviews, 800, 18);

        // visual - add a review
        Label add = mainStyle.TitleLabelStyle("Add Review!", 200, 18);
        Label reviewRating = style.LoginLabelStyle("Rating");
        TextField rate = new TextField(" ");
        rate.setMaxWidth(200);


        // Review Content
        Label cont = style.LoginLabelStyle("Review Content");
        TextField content = new TextField(" ");
        content.setMaxWidth(200);
        content.setMaxHeight(50);

        // add a review
        Button addReview = mainStyle.EnterButtonStyle();
        Stage finalStage = stage;

        // VBox
        VBox vBox = new VBox(mainStyle.getBlankLabel(15), menu, mainStyle.getBlankLabel(15),
                imageAndDesc, sim, mainStyle.getBlankLabel(25), review_show, mainStyle.getBlankLabel(10), add,
                mainStyle.getBlankLabel(10), reviewRating, rate, mainStyle.getBlankLabel(10), cont, content,
                mainStyle.getBlankLabel(10), addReview, mainStyle.getBlankLabel(20));

        vBox.prefWidthProperty().bind(stage.widthProperty().multiply(0.7));
        vBox.setStyle("-fx-background-color:" + "#ECF6D3" + ";");
        vBox.setAlignment(Pos.TOP_CENTER);

        // Scene
        //Scene scene = new Scene(vBox, 960, 600);

        // PrimaryStage
        stage = mainStyle.scrollStage(stage, vBox, Color.web("#ECF6D3"));
        stage.show();

        // #2

    } // end method showProductDetails

    @Override
    public void start(Stage stage) throws Exception {
        Product product = new Product("11A1");
        User.setUserName("asiatic");
        User.setUserType("customer");

        LoginStyle style = new LoginStyle();
        MainStyle mainStyle = new MainStyle();

        double ratio = 3;

        // TODO
        // add side/alternate view imges to this later
        Label besideImg = new Label("");
        besideImg.setMinWidth(50*ratio);
        besideImg.setMinHeight(125*ratio);
        besideImg.setStyle("-fx-background-color:" + Colours.DARK_GREEN + ";");
        //besideImg.setMinHeight(250*ratio);

        // product image
        Image defaultImg = new Image(product.getImagePath());
        ImageView prof = new ImageView(defaultImg);
        prof.setPreserveRatio(true);
        prof.setFitWidth(125*ratio);

        // product desc
        Label name = new Label (product.getName());
        name.setFont(Font.font("Verdana", FontWeight.BOLD, 15*ratio));
        name.setTextFill(Color.web("#556B4B"));

        Label productCost = new Label ("$" + product.getPrice() + " ");
        productCost.setFont(Font.font("Verdana", 15*ratio));

        Label rating = new Label ("Average Rating: " + Review.getAverageRating(product.getName()));
        rating.setFont(Font.font("Verdana", 10*ratio));

        Label productDescription = new Label (product.getDescription());
        productDescription.setFont(Font.font("Verdana", 10*ratio));

        // seller button
        Button sell = CheckoutStyle.CheckoutButtonStyle(product.getSeller());
        // SELLER BUTTON ACTION HERE

        // Label and button HBoxes
        Label stock = new Label ("Stock: " + product.getStock());
        Button favourite = CheckoutStyle.CheckoutButtonStyle("Add to Favourites");
        Button cart = CheckoutStyle.CheckoutButtonStyle("Add to Cart");
        HBox prod = new HBox (5, favourite, cart);

        // Full product written stuff
        VBox productDesc = new VBox(5, sell, name, productCost, rating, productDescription, stock, prod);

        // HBox to tie image and productDesc in together
        HBox imageAndDesc = new HBox (20, mainStyle.getBlankLabel(20), besideImg, prof, productDesc);
        imageAndDesc.setMaxWidth(2000);
        imageAndDesc.setAlignment(Pos.CENTER_LEFT);

        // Slideshows
        Slideshow slide = new Slideshow();

        // Similar
        CustomerInterface ci = new CustomerInterface();
        Label similar = mainStyle.TitleLabelStyle("Similar Products", 300, 23);

        // TODO
//        // for now, it only works customer, but can make work for seller also
//        if (User.userType.equals("Customer")) {
//            Customer customer = new Customer(User.userName);
//            customer.addToViewingHistory(product);
//        }
//
//        else {
//            Seller seller = new Seller(User.userName);
//        }
//        Customer customer = new Customer(User.userName);
        StackPane similarProducts = CustomerHomePage.MakeSlideshow(product.getSimilarProducts(), stage, ci.getMenuBar(stage));

        // Make prettier
        HBox prodSpacing = new HBox(15, mainStyle.getBlankLabel(25), similarProducts, mainStyle.getBlankLabel(25));
        VBox sim = new VBox(15, mainStyle.getBorderLabel(15), similar, prodSpacing);
        sim.setMaxWidth(1200);
        sim.setAlignment(Pos.CENTER_LEFT);

        // visual - all reviews
        String reviews = Review.getReviewsProduct(product.getName());
        Label review_show = mainStyle.TitleLabelStyle(reviews, 800, 18);

        // visual - add a review
        Label add = mainStyle.TitleLabelStyle("Add Review!", 200, 18);
        Label reviewRating = style.LoginLabelStyle("Rating");
        TextField rate = new TextField(" ");
        rate.setMaxWidth(200);


        // Review Content
        Label cont = style.LoginLabelStyle("Review Content");
        TextField content = new TextField(" ");
        content.setMaxWidth(200);
        content.setMaxHeight(50);

        // add a review
        Button addReview = mainStyle.EnterButtonStyle();
        Stage finalStage = stage;

        // VBox
        VBox vBox = new VBox(mainStyle.getBlankLabel(15), mainStyle.getBlankLabel(15),
                imageAndDesc, sim, mainStyle.getBlankLabel(25), review_show, mainStyle.getBlankLabel(10), add,
                mainStyle.getBlankLabel(10), reviewRating, rate, mainStyle.getBlankLabel(10), cont, content,
                mainStyle.getBlankLabel(10), addReview, mainStyle.getBlankLabel(20));

        //vBox.prefWidthProperty().bind(stage.widthProperty().multiply(0.9));
        vBox.setStyle("-fx-background-color:" + "#ECF6D3" + ";");
        vBox.setAlignment(Pos.CENTER);

        // Scene
        //Scene scene = new Scene(vBox, 960, 600);

        // PrimaryStage
        stage = mainStyle.scrollStage(stage, vBox, Color.web("#ECF6D3"));
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
