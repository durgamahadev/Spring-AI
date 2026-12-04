package com.rag.config;

import java.util.List;

import org.springframework.ai.model.transformer.KeywordMetadataEnricher;
import org.springframework.ai.model.transformer.SummaryMetadataEnricher;
import org.springframework.ai.model.transformer.SummaryMetadataEnricher.SummaryType;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CommonConfig {

	@Bean
	KeywordMetadataEnricher keyworkMetadataEnrich(OllamaChatModel model) {
		return KeywordMetadataEnricher.builder(model).keywordCount(10).build();
	}

	@Bean
	SummaryMetadataEnricher summaryMetadataEnrich(OllamaChatModel model) {
		return new SummaryMetadataEnricher(model, List.of(SummaryType.PREVIOUS, SummaryType.CURRENT, SummaryType.NEXT));
	}
}
