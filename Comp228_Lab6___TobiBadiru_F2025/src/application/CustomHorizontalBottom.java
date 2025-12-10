package application;

import java.time.LocalDate;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;

public class CustomHorizontalBottom extends HBox {

    public CustomHorizontalBottom() {

        setPadding(new Insets(10));
        setSpacing(10);
        setStyle("-fx-border-color: red");

        Label date = new Label("Today's Date: " + LocalDate.now());
        getChildren().add(date);
    }
}
