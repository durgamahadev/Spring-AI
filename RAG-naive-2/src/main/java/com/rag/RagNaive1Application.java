package com.rag;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.rag.service.ChatService;
import com.rag.service.IngestionPIpelineService;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class RagNaive1Application {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(RagNaive1Application.class, args);
		log.info("Application Started");
//		IngestionPIpelineService ingestionPIpelineService = applicationContext.getBean(IngestionPIpelineService.class);
//		ingestionPIpelineService.ingestion();
//		log.info("Data injection completed");
		log.info("Chat bot started....!");

		ChatService chatService = applicationContext.getBean(ChatService.class);
		chatService.commandLineChatBotRag();
	}

}
