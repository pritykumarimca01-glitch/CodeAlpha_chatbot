package com.chatbot;

import org.springframework.stereotype.Service;
import java.util.Scanner;

@Service
public class Chatbot {

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Chatbot started! Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String input = scanner.nextLine();

            String response = ResponseGenerator.getResponse(input);
            System.out.println("Bot: " + response);

            if (input.equalsIgnoreCase("bye")) break;
        }

        scanner.close();
    }
}
