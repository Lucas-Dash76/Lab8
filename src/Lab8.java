
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
//https://github.com/Lucas-Dash76/Lab8

/**
 *
 * @author 2389873
 */
public class Lab8 extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args); 
    }

    @Override
    public void start(Stage stage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("Lab8FXML.fxml"));
            Scene s = new Scene(root);
            stage.setScene(s);
            stage.show();
        } catch (IOException ex) {
            Logger.getLogger(Lab8.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
