package gui_files;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import stylize_gui_files.MainStyle;

public class HelpPage extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        
    }

    /**
     * A static method that shows the contact page with settings
     * @param stage The stage to show
     * @param menuBar The menubar to show
     */
    public static void ContactPage(Stage stage, HBox menuBar) {

//        // Call style
//        MainStyle style = new MainStyle();
//
//        // Contact Page image
//        Image supportzone = new Image("Help Pages/Contact_Page.png");
//        ImageView support = new ImageView(supportzone);
//
//        // Modify image view
//        support.setPreserveRatio(true);
//        support.setFitWidth(800);
//
//        // Show in VBox with menu
//        VBox showSupport = new VBox(5);
//        showSupport.getChildren().addAll(style.getBlankLabel(25), menuBar, style.getBlankLabel(25), support);
//        showSupport.setAlignment(Pos.TOP_CENTER);
//
//        // Set scene, show scene
//        Scene scene = new Scene(showSupport, 500, 400);
//        stage.setScene(scene);
//        stage.setFullScreen(true);
//        stage.setFullScreenExitHint("");
//        stage.show();
    }
}
