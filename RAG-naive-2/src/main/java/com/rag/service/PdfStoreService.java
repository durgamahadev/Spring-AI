package com.rag.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PdfStoreService {

	private final VectorStore store;
	
	
	public void embeddingAndStore(List<Document> chunks) {
		store.add(chunks);
	}

}
