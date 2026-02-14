package org.example.csc311_gui_basics;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javax.swing.text.html.ImageView;

public class Controller {
    @FXML
    private Label nameLabel;

    @FXML
    private ImageView image;

    @FXML
    private Button rotateButton;
    private double rotation =0;

    @FXML
    void handleRotate() {
        rotation += 0.5;
        nameLabel.setRotate(rotation);
    }



}