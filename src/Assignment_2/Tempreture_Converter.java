/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Tempreture_Converter  extends Application{
    FlowPane pane = new FlowPane();
    Label label1=new Label("Enter Celsius Tempreture");
    TextField celsuis=new TextField();
    HBox hbox1=new HBox(celsuis);
    VBox vbox  = new VBox();

    RadioButton fahrenheit=new RadioButton("Fahrenheit");
    RadioButton kelvin=new RadioButton("Kelvin");
    ToggleGroup radios=new ToggleGroup();
    HBox hbox2=new HBox();
   
    
    Label label2 = new Label();
    public static void main(String[] args) {
    launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
     hbox1.setAlignment(Pos.CENTER);
     celsuis.setMinWidth(300);
    fahrenheit.setToggleGroup(radios);
    kelvin.setToggleGroup(radios);   
    fahrenheit.setOnAction(e->{
        double cels= Integer.parseInt(celsuis.getText());
        label2.setText("New Temperature in "+ fahrenheit.getText()+" is :" +String.valueOf(cels*9/5+32));
    });
    kelvin.setOnAction(e->{
        double cels= Integer.parseInt(celsuis.getText());
        label2.setText("New Temperature in " + kelvin.getText()+ " is :" +String.valueOf(cels+273.15));
    });
    
    
    hbox2.getChildren().addAll(fahrenheit,kelvin);
    pane.getChildren().addAll(label1,hbox1,hbox2,label2);
    pane.setAlignment(Pos.CENTER);
    pane.setVgap(15);
    pane.setHgap(15);
    Scene scene = new Scene(pane); 
    stage.setScene(scene);
    stage.setTitle("Tempreture Converter");
    stage.setMaxWidth(300);
    stage.setMinHeight(400);
    
    stage.show();
    
    }
    
}
