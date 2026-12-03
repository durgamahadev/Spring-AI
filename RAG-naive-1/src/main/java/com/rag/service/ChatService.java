package com.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {
	private final ChatClient client;

	public String chat(String prompt) {
		return client.prompt().messages(new UserMessage(prompt)).call().content();
	}

}
