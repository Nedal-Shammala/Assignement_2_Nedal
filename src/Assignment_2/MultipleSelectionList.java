/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_2;


import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author nedal
 */
public class MultipleSelectionList extends Application {

    ListView leftList;
    ListView rightList=new ListView();
    Button copyButton=new Button("Copy");
    VBox vbox1=new VBox();
    VBox vbox2=new VBox();
    VBox vbox3=new VBox();
    HBox hbox=new HBox();
    String country[] = {"Ireland", "Spain", "Egypt", "North Ireland", "Palestine"};

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        FlowPane pane = new FlowPane();
        ObservableList<String> obList=FXCollections.observableArrayList(country);
        leftList=new ListView(obList);
        leftList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        leftList.setPrefSize(100, 150);
        rightList.setPrefSize(100, 150);
        vbox1.getChildren().addAll(leftList);
        vbox2.getChildren().addAll(copyButton);
        vbox2.setAlignment(Pos.CENTER);
        copyButton.setOnAction(e->{
            if(leftList.getSelectionModel().getSelectedItems().isEmpty()){
                Alert alert=new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("No such items been selected");
                alert.showAndWait();

            }else
                rightList.getItems().addAll(leftList.getSelectionModel().getSelectedItems());
        });
        vbox3.getChildren().add(rightList);
        pane.getChildren().addAll(vbox1,vbox2,vbox3);
        pane.setAlignment(Pos.CENTER);
        pane.setHgap(10);
        Scene scene = new Scene(pane);
        stage.setTitle("Multiple Selection List");
        stage.setMinWidth(600);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();

    }

}
