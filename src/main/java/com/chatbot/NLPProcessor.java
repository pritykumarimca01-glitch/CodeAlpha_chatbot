package com.chatbot;

import java.util.*;

public class NLPProcessor {

    public static List<String> tokenize(String input) {
        List<String> tokens = new ArrayList<>();
        String[] words = input.toLowerCase().split("\\s+");
        for (String word : words) {
            tokens.add(word.replaceAll("[^a-zA-Z]", ""));
        }
        return tokens;
    }
}
