/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Assignment_2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Optional;
import java.util.Scanner;
import javafx.application.Application;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;

public class File_View extends Application {

    MenuBar menuBar;
    Menu file;
    Menu edit;
    MenuItem open;
    MenuItem close;
    MenuItem exit;
    MenuItem font;
    MenuItem color;
    TextField size = new TextField();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        BorderPane borderPane = new BorderPane();
        TextArea txr = new TextArea();
        MenuBar menuBar = new MenuBar();
        file = new Menu("File");
        edit = new Menu("Edit");
        open = new MenuItem("Open");
        open.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setInitialDirectory(new File("src/Assignment_2"));
            File selectedFile = fileChooser.showOpenDialog(stage);
            try {
                Scanner scanner = new Scanner(selectedFile);
                while (scanner.hasNext()) {
                    txr.appendText(scanner.nextLine() + "\n");
                }
                scanner.close();
                txr.setEditable(true);
                txr.setWrapText(true);
            } catch (FileNotFoundException ex) {
                ex.printStackTrace();
            }

        });
        close = new MenuItem("Close");
        close.setOnAction(e -> {
            txr.setText("");
            txr.setEditable(false);

        });
        exit = new MenuItem("Exit");
        exit.setOnAction(e -> {
            stage.close();

        });

        file.getItems().addAll(open, close, exit);
        font = new MenuItem("Font");
        font.setOnAction(e -> {
            TextInputDialog textInputdialog = new TextInputDialog("5");
            textInputdialog.setTitle("set font size");
            textInputdialog.setHeaderText("Please enter a value");
            textInputdialog.setContentText("Font size:");
            textInputdialog.showAndWait().ifPresent(value -> {
                txr.setStyle(txr.getStyle()+ "-fx-font-size:" + value + "pt;");
                
            });
        });
        color = new MenuItem("Color");
         color.setOnAction(e -> {
            ChoiceDialog choiceDialog = new ChoiceDialog("black");
            choiceDialog.setTitle("set color");
            choiceDialog.setHeaderText("Select a color from the list");
            choiceDialog.setContentText("Choose color:");
            choiceDialog.getItems().addAll("Red","Brown","Blue");
            choiceDialog.showAndWait().ifPresent(value -> {
                txr.setStyle(txr.getStyle()+"-fx-text-fill:" + choiceDialog.getSelectedItem()+";");
            });
        });
        
        edit.getItems().addAll(font, color);
        menuBar.getMenus().addAll(file, edit);

        txr.setPrefColumnCount(20);
        txr.setPrefRowCount(15);
        borderPane.setTop(menuBar);
        borderPane.setCenter(txr);

        Scene scene = new Scene(borderPane);

        stage.setTitle("File View");
        stage.setScene(scene);
        stage.show();

    }
}
