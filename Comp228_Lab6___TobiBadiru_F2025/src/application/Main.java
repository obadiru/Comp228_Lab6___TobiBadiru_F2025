package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        BorderPane pane = new BorderPane();

        // top image
        pane.setTop(new CustomHorizontalTop());

        // bottom date
        pane.setBottom(new CustomHorizontalBottom());

        // center form
        pane.setCenter(new EmploymentForm());

        // simple left and right panes
        pane.setLeft(new CustomPane("Left"));
        pane.setRight(new CustomPane("Right"));

        Scene scene = new Scene(pane, 900, 600);

        primaryStage.setTitle("Employment Form Example");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
