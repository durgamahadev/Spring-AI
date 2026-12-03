package com.rag.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatModel.ChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.genai.Client;

@Configuration
public class GeminiConfig {

	@Bean
	GoogleGenAiChatModel geminiChatModel() {
		return GoogleGenAiChatModel.builder()
				.genAiClient(Client.builder().apiKey(System.getenv("GEMINI_API_KEY")).build())
				.options(
						GoogleGenAiChatOptions.builder()
						.model(ChatModel.GEMINI_3_5_FLASH_LITE)
						.maxTokens(1000).build())
				.build();
	}

	@Bean
	ChatClient geminiChatClient(@Autowired GoogleGenAiChatModel genAiChatModel) {
		return ChatClient.builder(genAiChatModel).build();
	}
}
