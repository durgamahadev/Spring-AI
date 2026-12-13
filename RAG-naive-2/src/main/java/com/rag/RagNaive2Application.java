package com.rag;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.rag.service.ChatService;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class RagNaive2Application {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(RagNaive2Application.class, args);
		log.info("Chat bot started....!");
		ChatService chatService = applicationContext.getBean(ChatService.class);
		chatService.commandLineChatBotRag();
	}

}
