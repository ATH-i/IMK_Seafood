/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXML.java to edit this template
 */
package uasimk.pkg2024130020;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

/**
 *
 * @author Andrew th
 */
public class UASIMK2024130020 extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("FXMLDocument_1.fxml"));
        
        Scene scene = new Scene(root);
        
        stage.setOnCloseRequest(new 
        EventHandler<WindowEvent>() {
        public void handle(final WindowEvent windowEvent) {
        Alert al=new Alert(Alert.AlertType.CONFIRMATION,
                "Eh tidak jadi pesan?",
                ButtonType.OK,ButtonType.CANCEL);
        al.showAndWait();
        if(al.getResult()==ButtonType.CANCEL) windowEvent.consume();
            }        
        }
        );
        
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
