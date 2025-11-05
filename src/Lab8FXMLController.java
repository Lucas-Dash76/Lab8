/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

/**
 * FXML Controller class
 *
 * @author 2389873
 */
public class Lab8FXMLController implements Initializable {

    



    private enum PenSize {
        SMALL(2),
        MEDIUM(4),
        LARGE(6);
        
        private final int radius;
        
        PenSize(int radius) {this.radius = radius;}
        
        public int getRadius() {return radius;}
     };
    
    @FXML
    private Pane drawingAreaPane;
    @FXML
    private RadioButton blackbtn;
    @FXML
    private ToggleGroup colorTg;
    @FXML
    private RadioButton redbtn;
    @FXML
    private RadioButton bluebtn;
    @FXML
    private RadioButton greenbtn;
    @FXML
    private RadioButton smallbtn;
    @FXML
    private ToggleGroup sizeTg;
    @FXML
    private RadioButton medbtn;
    @FXML
    private RadioButton bigbtn;
    @FXML
    private Button undobtn;
    @FXML
    private Button clearbtn;

    private PenSize radius = PenSize.MEDIUM;
    private Paint brushColor = Color.BLACK;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        blackbtn.setUserData(Color.BLACK);
        redbtn.setUserData(Color.RED);
        bluebtn.setUserData(Color.BLUE);
        greenbtn.setUserData(Color.GREEN);
        smallbtn.setUserData(PenSize.SMALL);
        medbtn.setUserData(PenSize.MEDIUM);
        bigbtn.setUserData(PenSize.LARGE);
    }   
   
        @FXML
    private void drawingAreaMouseDragged(MouseEvent event) {
  
        
        Circle c = new Circle(event.getX(), event.getY(), radius.getRadius());
        if (event.getX() > drawingAreaPane.getMaxWidth()) {
        c.setFill(brushColor);
        drawingAreaPane.getChildren().add(c);
        }
    }

    @FXML
    private void colorRadioButton(ActionEvent event) {
        brushColor = (Paint) colorTg.getSelectedToggle().getUserData();
        
    }

    @FXML
    private void sizeRadioButton(ActionEvent event) {
        radius = (PenSize) sizeTg.getSelectedToggle().getUserData();
    }

    @FXML
    private void undoBtnPressed(ActionEvent event) {
        if(drawingAreaPane.getChildren().size() > 0) {
            drawingAreaPane.getChildren().removeLast();
        }
    }
    @FXML
    private void clearBtnPressed(ActionEvent event) {
        drawingAreaPane.getChildren().removeAll(drawingAreaPane.getChildren());
    }
   
}
