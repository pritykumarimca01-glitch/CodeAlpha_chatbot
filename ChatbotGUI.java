import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatbotGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("AI Chatbot");
        JTextArea chatArea = new JTextArea();
        JTextField inputField = new JTextField();
        JButton sendButton = new JButton("Send");

        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        frame.add(panel, BorderLayout.SOUTH);

        // Button Action
        sendButton.addActionListener(e -> {
            String input = inputField.getText();
            chatArea.append("You: " + input + "\n");

            String response = ResponseGenerator.getResponse(input);
            chatArea.append("Bot: " + response + "\n\n");

            inputField.setText("");
        });

        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}