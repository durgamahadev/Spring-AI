package com.rag.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.model.transformer.KeywordMetadataEnricher;
import org.springframework.ai.model.transformer.SummaryMetadataEnricher;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PdfTransformService {
	private final KeywordMetadataEnricher keywordMetadataEnricher;
	private final SummaryMetadataEnricher summaryMetadataEnricher;

	public List<Document> splitDocumentsToChunks(List<Document> documents) {
		TokenTextSplitter splitter = TokenTextSplitter.builder().withChunkSize(500).withChunkOverlap(100).build();
		return splitter.apply(documents);
	}

	public List<Document> enrichChunksByKeyword(List<Document> documents) {
		return keywordMetadataEnricher.transform(documents);
	}

	public List<Document> enrichChunksBySummary(List<Document> documents) {
		return summaryMetadataEnricher.transform(documents);
	}

}
