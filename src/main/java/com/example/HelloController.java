package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

/**
 * Controller layer: mediates between the view (FXML) and the model.
 */
public class HelloController {

    private final HelloModel model = new HelloModel();
    public ListView<NtfyMessage> messageView;
    public TextField messageText;

    @FXML
    private Button button;

    @FXML
    private void initialize() {
        messageView.setItems(model.getMessages());
    }

    public void sendMessage(ActionEvent actionEvent) {
        model.sendMessage();
    }
}
