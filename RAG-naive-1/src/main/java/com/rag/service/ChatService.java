package com.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {
	private final ChatClient client;
	private final CommandLineChatBotService cmdChatBotService;
	private final VectorStore vectorStore;

	public String chat(String prompt) {
		return client.prompt().messages(new UserMessage(prompt)).call().content();
	}

	public void commandLineChatBot() {
		cmdChatBotService.chatBot(client.prompt());
	}

	public void commandLineChatBotRag() {
		Advisor questionAnswerAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
				.searchRequest(SearchRequest.builder()
						.build())
				// .promptTemplate(null)//own prompt or used default template from Spring AI
				.build();

		cmdChatBotService.chatBot(client.prompt().advisors(questionAnswerAdvisor));
	}
}
