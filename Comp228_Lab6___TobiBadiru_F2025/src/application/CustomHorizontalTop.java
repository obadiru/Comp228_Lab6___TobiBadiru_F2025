package application;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;

public class CustomHorizontalTop extends HBox {

    public CustomHorizontalTop() {

        setPadding(new Insets(10));
        setSpacing(10);
        setStyle("-fx-border-color: red");

        // put your picture here
        Image img = new Image("file:src/application/myimage.jpg");

        ImageView view = new ImageView(img);
        view.setFitHeight(80);
        view.setPreserveRatio(true);

        getChildren().add(view);
    }
}
