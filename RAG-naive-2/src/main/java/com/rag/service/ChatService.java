package com.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.Builder;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.preretrieval.query.transformation.QueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.retrieval.search.DocumentRetriever;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {
	private static final PromptTemplate noThinkPrompt = new PromptTemplate("""
			/no_think
			Given a user query, rewrite it to provide better results when querying a {target}.
			Remove any irrelevant information, and ensure the query is concise and specific.
			Original query: {query}
			Rewritten query:
			""");

	private final ChatClient client;
	private final CommandLineChatBotService cmdChatBotService;
	private final VectorStore vectorStore;
	private final OllamaChatModel ollamaChatModel;

	public String chat(String prompt) {
		return client.prompt().messages(new UserMessage(prompt)).call().content();
	}

	public void commandLineChatBot() {
		cmdChatBotService.chatBot(client.prompt());
	}

	public void commandLineChatBotRag() {

		Advisor simpleLoggerAdvisor = SimpleLoggerAdvisor.builder().build();
		Builder ollamaClientBuilder = ChatClient.builder(ollamaChatModel)
				.defaultAdvisors(SimpleLoggerAdvisor.builder().build());
		DocumentRetriever documentRetriever = VectorStoreDocumentRetriever.builder().vectorStore(vectorStore)
				.topK(5).build();

		QueryTransformer queryTransformer = RewriteQueryTransformer.builder().promptTemplate(noThinkPrompt)
				.chatClientBuilder(ollamaClientBuilder).build();

		Advisor questionAnswerAdvisor = RetrievalAugmentationAdvisor.builder()
				.documentRetriever(documentRetriever)
				.queryTransformers(queryTransformer)
				.queryAugmenter(ContextualQueryAugmenter.builder()
			                .allowEmptyContext(false) 
			                .build())
				.build();
		
		
		cmdChatBotService.chatBot(client.prompt().advisors(simpleLoggerAdvisor, questionAnswerAdvisor));
	}
}
