package com.example;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Model layer: encapsulates application data and business logic.
 */
public class HelloModel {

    private final NftyConnection connection;

    private final ObservableList<NtfyMessage> messages = FXCollections.observableArrayList();
    private final StringProperty messageToSend = new SimpleStringProperty();

    public HelloModel(NftyConnection connection){
        this.connection = connection;
        receiveMessage();
    }

    public String getMessageToSend() {
        return messageToSend.get();
    }

    public StringProperty messageToSendProperty() {
        return messageToSend;
    }

    public void setMessageToSend(String message){
        messageToSend.set(message);
    }

    public ObservableList<NtfyMessage> getMessages() {
        return messages;
    }

    public void sendMessage(){
        connection.send(messageToSend.get());
    }

    public void receiveMessage() {
        connection.receive(m -> Platform.runLater(() -> messages.add(m)));
    }
}
