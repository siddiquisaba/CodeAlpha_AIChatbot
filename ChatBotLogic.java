package com.codealpha.chatbot;

import java.util.HashMap;
import java.util.Map;

public class ChatBotLogic {

    private Map<String, String> responses;

    public ChatBotLogic() {

        responses = new HashMap<>();

        responses.put("hello", "Hello! Welcome.");
        responses.put("hi", "Hi! How can I help you?");
        responses.put("how are you", "I am doing great.");
        responses.put("java", "Java is a powerful object-oriented programming language.");
        responses.put("oop", "OOP stands for Object Oriented Programming.");
        responses.put("internship", "Internships help you gain practical experience.");
        responses.put("bye", "Goodbye! Have a nice day.");
    }

    public String getResponse(String message) {

        message = message.toLowerCase();

        for (String key : responses.keySet()) {

            if (message.contains(key)) {
                return responses.get(key);
            }
        }

        return "Sorry, I don't understand that question.";
    }
}
