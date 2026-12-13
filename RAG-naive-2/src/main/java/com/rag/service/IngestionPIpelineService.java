package com.rag.service;

import java.util.LinkedList;
import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IngestionPIpelineService {

	@Value("classpath:/Parida_and_Daughters_HR_Policy_Manual.pdf")
	Resource pdfFile;

	private final PdfExtractService extractService;
	private final PdfTransformService transformService;
	private final PdfStoreService storeService;

	public void ingestion() {
		List<Document> chunks = new LinkedList<>();

		chunks = extractService.extractPdfPerPage(pdfFile);
		chunks = transformService.splitDocumentsToChunks(chunks);
		transformService.enrichChunksByKeyword(chunks);
		transformService.enrichChunksBySummary(chunks);
		storeService.embeddingAndStore(chunks);
	}

}
