package com.rag.service;

import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.ParagraphPdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PdfExtractService {

	@Value("classpath:/Parida_and_Daughters_HR_Policy_Manual.pdf")
	private final Resource pdfFile;

	public List<Document> extractPdfPerPage() {
		
		PdfDocumentReaderConfig readerConfig = PdfDocumentReaderConfig.builder()
		.withPageTopMargin(0)
		.withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
			.withNumberOfTopTextLinesToDelete(0)
			.build())
		.withPagesPerDocument(1)
		.build();

		PagePdfDocumentReader perPageReader = new PagePdfDocumentReader(this.pdfFile,readerConfig);
		return perPageReader.read();
	}
	
public List<Document> extractPdfPerParagraph() {
		
		PdfDocumentReaderConfig readerConfig = PdfDocumentReaderConfig.builder()
		.withPageTopMargin(0)
		.withPageExtractedTextFormatter(ExtractedTextFormatter.builder()
			.withNumberOfTopTextLinesToDelete(0)
			.build())
		.withPagesPerDocument(1)
		.build();

		
		
		ParagraphPdfDocumentReader paragraphReader = new ParagraphPdfDocumentReader(this.pdfFile,readerConfig);
		return paragraphReader.read();
	}

}
