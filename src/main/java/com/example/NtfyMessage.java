package com.example;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record NtfyMessage(String id, Long time, String event, String topic, String message) {
    @Override
    public String toString() {
        return "Topic/" + topic + "/ " + message;
    }
}
