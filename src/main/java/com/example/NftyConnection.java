package com.example;

import java.util.function.Consumer;

public interface NftyConnection {

    boolean send(String message);

    void receive(Consumer<NtfyMessage> messageHandler);
}
