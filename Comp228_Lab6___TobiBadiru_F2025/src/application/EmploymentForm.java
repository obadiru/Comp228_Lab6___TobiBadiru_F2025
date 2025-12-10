package application;



import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmploymentForm extends GridPane {

    
    // this is how i connect to mysql
    
    private Connection connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");  
            String url = "jdbc:mysql://localhost:3306/week9_LabWork_TobiBadiru";
            String username = "root";   
            String password = "3940";  
            
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("Connection Successful!");
            return conn;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public EmploymentForm() {

        setPadding(new Insets(20));
        setVgap(10);
        setHgap(10);
        setStyle("-fx-border-color: red");

        Label title = new Label("Employment Application Form");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        add(title, 0, 0, 2, 1);

        //form fields
        
        TextField firstName = new TextField();
        add(new Label("First Name *"), 0, 1);
        add(firstName, 1, 1);

        TextField lastName = new TextField();
        add(new Label("Last Name *"), 0, 2);
        add(lastName, 1, 2);

        TextField email = new TextField();
        add(new Label("Email *"), 0, 3);
        add(email, 1, 3);

        TextField portfolio = new TextField("http://");
        add(new Label("Portfolio Website"), 0, 4);
        add(portfolio, 1, 4);

        TextField position = new TextField();
        add(new Label("Position Applying For *"), 0, 5);
        add(position, 1, 5);

        TextField salary = new TextField();
        add(new Label("Salary Requirements"), 0, 6);
        add(salary, 1, 6);

        TextField start = new TextField();
        add(new Label("When Can You Start?"), 0, 7);
        add(start, 1, 7);

        TextField phone = new TextField();
        add(new Label("Phone *"), 0, 8);
        add(phone, 1, 8);

        TextField fax = new TextField();
        add(new Label("Fax"), 0, 9);
        add(fax, 1, 9);

        ToggleGroup group = new ToggleGroup();
        RadioButton yes = new RadioButton("Yes");
        RadioButton no = new RadioButton("No");
        RadioButton unsure = new RadioButton("Not Sure");
        yes.setToggleGroup(group);
        no.setToggleGroup(group);
        unsure.setToggleGroup(group);

        HBox relocateBox = new HBox(10, yes, no, unsure);
        add(new Label("Willing to Relocate?"), 0, 10);
        add(relocateBox, 1, 10);

        TextField company = new TextField();
        add(new Label("Last Company Worked For"), 0, 11);
        add(company, 1, 11);

        TextArea comments = new TextArea();
        comments.setPrefHeight(120);
        add(new Label("Comments / Questions"), 0, 12);
        add(comments, 1, 12);

        // buttons
        Button submit = new Button("Submit");
        Button read = new Button("Read Records");

        HBox buttons = new HBox(10, submit, read);
        add(buttons, 1, 13);

        // submit button/ into database
        
        submit.setOnAction(e -> {
            try {
                Connection conn = connectDB();

                String sql = "INSERT INTO employment_app (firstName, lastName, email, portfolio, position, salary, startDate, phone, fax, relocate, company, comments) "
                           + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setString(1, firstName.getText());
                stmt.setString(2, lastName.getText());
                stmt.setString(3, email.getText());
                stmt.setString(4, portfolio.getText());
                stmt.setString(5, position.getText());
                stmt.setString(6, salary.getText());
                stmt.setString(7, start.getText());
                stmt.setString(8, phone.getText());
                stmt.setString(9, fax.getText());

                String relocateValue =
                        yes.isSelected() ? "Yes" :
                        no.isSelected() ? "No" :
                        "Not Sure";

                stmt.setString(10, relocateValue);
                stmt.setString(11, company.getText());
                stmt.setString(12, comments.getText());

                stmt.executeUpdate();
                System.out.println("Record Inserted!");

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // read button
        
        read.setOnAction(e -> {
            try {
                Connection conn = connectDB();

                String sql = "SELECT * FROM employment_app";
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                comments.clear();
                comments.appendText("=== ALL RECORDS ===\n\n");

                while (rs.next()) {
                    comments.appendText(
                        "ID: " + rs.getInt("id") + "\n" +
                        "Name: " + rs.getString("firstName") + " " + rs.getString("lastName") + "\n" +
                        "Email: " + rs.getString("email") + "\n" +
                        "Phone: " + rs.getString("phone") + "\n" +
                        "Position: " + rs.getString("position") + "\n" +
                        "----------------------------\n"
                    );
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setAlignment(Pos.TOP_CENTER);
    }
}