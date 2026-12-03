package com.rag;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.rag.service.CommandLineChatBotService;

@SpringBootApplication
public class RagNaive1Application {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(RagNaive1Application.class, args);

		CommandLineChatBotService chatService = applicationContext.getBean(CommandLineChatBotService.class);
		ChatClient client = applicationContext.getBean(ChatClient.class);
		chatService.chatBot(client.prompt());
	}

}
