/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class login_page extends Application {

    Label welcome;
    Label username;
    Label password;
    Label error;
    TextField name;
    PasswordField pass;
    Button sign_in;
    Button exit;
    VBox vbox1;
    HBox hbox1;
    HBox hbox2;
    HBox hbox3;
    HBox hbox4;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        welcome = new Label("Welcome");
        welcome.setId("welcome");
        username = new Label("User Name:");
        username.getStyleClass().add("label_style");
        password = new Label("Password:");
        password.getStyleClass().add("label_style");
        name = new TextField();
        pass = new PasswordField();
        error=new Label();
        error.setId("error");
        sign_in = new Button("Sign in");
        sign_in.getStyleClass().add("buttons");
        sign_in.setOnAction(e -> {

            try {
                Scanner in = new Scanner(new File("./src/Assignment_2/password.txt"));
                while (in.hasNextLine()) {
                    if (name.getText().equals(in.next()) && pass.getText().equals(in.next())) {
                       new Options_Screen();
                    }else
                        error.setText("Invalid username or password");
                }
                in.close();
            } catch (FileNotFoundException ex) {
                    ex.printStackTrace();
            }

        });
        exit = new Button("Exit");
        exit.getStyleClass().add("buttons");
        exit.setOnAction(e->{
            stage.close();
        });
        hbox1 = new HBox();
        hbox1.getChildren().add(welcome);
        hbox2 = new HBox(10);
        hbox2.getChildren().addAll(username, name);
        hbox3 = new HBox(10);
        hbox3.getChildren().addAll(password, pass);
        hbox4 = new HBox(10);
        hbox4.getChildren().addAll(sign_in, exit);
        hbox4.setAlignment(Pos.CENTER_RIGHT);
        
        
        
        vbox1 = new VBox(10);
        vbox1.getChildren().addAll(hbox1, hbox2, hbox3,error, hbox4);

        FlowPane pane = new FlowPane();
        pane.getChildren().add(vbox1);
        pane.setAlignment(Pos.CENTER);
        pane.setMinSize(200, 200);
        Scene scene = new Scene(pane);
        scene.getStylesheets().add("file:src/Assignment_2/Style.css");
        stage.setScene(scene);
        stage.setTitle("Login Page");
        stage.show();

    }
}
