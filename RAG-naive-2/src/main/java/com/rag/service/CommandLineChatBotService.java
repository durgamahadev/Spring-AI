package com.rag.service;

import java.util.Scanner;

import org.springframework.ai.chat.client.ChatClient.ChatClientRequestSpec;
import org.springframework.stereotype.Service;

@Service
public class CommandLineChatBotService {

	public void chatBot(ChatClientRequestSpec request) {
		System.out.println("This a Command line Chatbot Appliciton,You can ask anything");

		Scanner scanner = new Scanner(System.in);
		// Wait for "start"
		System.out.println("Type 'start' to begin (or 'exit'/'stop' to quit).");
		while (true) {
			String cmd = scanner.nextLine().trim();
			if (cmd.equalsIgnoreCase("start")) {
				break;
			}
			if (cmd.equalsIgnoreCase("exit") || cmd.equalsIgnoreCase("stop")) {
				System.out.println("Chat ended.");
				scanner.close();
				return;
			}
			System.out.println("Please type 'start' to begin.");
		}
		System.out.println("Chat started. Type 'exit' or 'stop' to quit.\n");

		// Infinite chat loop
		while (true) {
			System.out.print("User: ");
			String input = scanner.nextLine().trim();

			if (input.equalsIgnoreCase("exit") || input.equalsIgnoreCase("stop")) {
				System.out.println("AI: Goodbye!");
				break;
			}
			if (input.isEmpty()) {
				continue;
			}

			String response = request.user(input).call().content();
			System.out.println("AI: " + response + "\n");
		}
		scanner.close();

	}

}
