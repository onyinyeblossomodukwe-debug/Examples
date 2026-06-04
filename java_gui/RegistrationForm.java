package java_gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;



public class RegistrationForm extends Application  {


    @Override
    public void start(Stage primaryStage) {
        // Create the grip pane for Layout
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10,10,10,10));
        grid.setVgap(8);
        grid.setHgap(10);


        // Labels
        Label nameLabel = new Label("Name:");
        Label emailLabel = new Label("Email:");
        Label passwordLabel = new Label("Password");

        Label statusLabel = new Label();

        // Text Field and Password field
        TextField nameField = new TextField();
        TextField emailField = new TextField();
        PasswordField passwordField = new PasswordField();


        // Button
        Button submitButton = new Button("Submit");
        Button cancelButton = new Button("Cancel");

        grid.add(nameLabel, 0,0);
        grid.add(nameField, 1,0);
        grid.add(emailLabel, 0,1);
        grid.add(emailField, 1,1);
        grid.add(passwordLabel, 0,2);
        grid.add(passwordField, 1,2);
        grid.add(submitButton, 0, 3);
        grid.add(cancelButton, 1, 3);
        grid.add(statusLabel, 10, 3);
         

        submitButton.setOnAction(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
               
        
          if(name.isEmpty() || email.isEmpty()  || password.isEmpty()){
           statusLabel.setText("All fields are required");
            statusLabel.setStyle("-fx-text-fill: red");
          }else{ 
            statusLabel.setText("Registration successful");
            statusLabel.setStyle("-fx-text-fill: green");
          }
        
        });


        Scene scene = new Scene(new StackPane(grid), 640, 780);
        primaryStage.setScene(scene);
        primaryStage.show();
        }

    public static void main(String[] args) {
        launch();
    }
}
