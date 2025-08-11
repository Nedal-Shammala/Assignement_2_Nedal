/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_2;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Options_Screen extends Stage {

    Button addStudent;
    Button viewStudent;
    VBox vbox;

    public Options_Screen() {
        
        addStudent = new Button("Add Student");
        addStudent.getStyleClass().add("buttons");
        viewStudent = new Button("View Student");
        viewStudent.getStyleClass().add("buttons");
        vbox = new VBox();
        vbox.setSpacing(10);
        vbox.getChildren().addAll(addStudent, viewStudent);
        setTitle("Options Page");
        FlowPane pane = new FlowPane();
        pane.getChildren().addAll(vbox);
        pane.setAlignment(Pos.CENTER);
        pane.setHgap(15);
        pane.setMinSize(200, 300);
        Scene scene = new Scene(pane);
         scene.getStylesheets().add("file:src/Assignment_2/Style.css");
        setScene(scene);
        show();
    }

}
