package com.chatbot;

import java.util.*;

public class ResponseGenerator {

    public static String getResponse(String input) {

        List<String> tokens = NLPProcessor.tokenize(input);

        if (tokens.contains("hello") || tokens.contains("hi")) {
            return "Hello! How can I help you?";
        }

        if (tokens.contains("name")) {
            return "I am a Java Chatbot 🤖";
        }

        if (tokens.contains("how") && tokens.contains("you")) {
            return "I'm just code, but I'm doing great!";
        }

        if (tokens.contains("bye")) {
            return "Goodbye! Have a nice day!";
        }

        int score = 0;
        for (String word : tokens) {
            if (word.equals("help")) score++;
            if (word.equals("problem")) score++;
        }

        if (score > 0) {
            return "I'm here to help. Please describe your issue.";
        }

        return "Sorry, I didn't understand that.";
    }
}
