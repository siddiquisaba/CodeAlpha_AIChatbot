package com.codealpha.chatbot;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChatBotGUI extends JFrame implements ActionListener {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private ChatBotLogic bot;

    public ChatBotGUI() {

        bot = new ChatBotLogic();

        setTitle("AI ChatBot");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");

        sendButton.addActionListener(this);
        inputField.addActionListener(this);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! I am your AI ChatBot.\n");

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userMessage =
                inputField.getText().trim();

        if (userMessage.isEmpty()) {
            return;
        }

        chatArea.append("You: "
                + userMessage + "\n");

        String response =
                bot.getResponse(userMessage);

        chatArea.append("Bot: "
                + response + "\n\n");

        inputField.setText("");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                ChatBotGUI::new
        );
    }
}

