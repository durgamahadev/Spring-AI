package com.vector.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.ai.ollama.OllamaEmbeddingModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import com.vector.dto.Movie;
import com.vector.dto.MovieData;
import com.vector.dto.MovieMatch;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

@Service
@Slf4j
@RequiredArgsConstructor
public class MovieRecommendationService {
	private final OllamaEmbeddingModel embeddingModel;
	private final JsonMapper jsonMapper;

	private List<Movie> movies = new ArrayList<>();
	private @Value("classpath:/movies.json") Resource movieJson;

	@PostConstruct
	private void prepareAndstoreEmbeddings() {

		try {
			InputStream inputStream = movieJson.getInputStream();
			List<MovieData> moviesData = jsonMapper.readValue(inputStream, new TypeReference<List<MovieData>>() {
			});

			for (MovieData movieData : moviesData) {
				float[] embed = embeddingModel.embed(movieData.getDescription());
				log.info("{} movie embeddings are generated", movieData.getTitle());
				Movie movie = new Movie();
				movie.setTitle(movieData.getTitle());
				movie.setDescription(movieData.getDescription());
				movie.setEmbedd(embed);

				movies.add(movie);
			}

			inputStream.close();
			log.info("Movies vector embeddings are ready...!");

		} catch (JacksonException | IOException e) {
			e.printStackTrace();
		}

	}

	public List<MovieMatch> search(String query) {
		float[] embed = embeddingModel.embed(query);
		List<MovieMatch> matches = new ArrayList<>();

		for (Movie movie : movies) {
			double match = cosineSimilarity(embed, movie.getEmbedd());
			MovieMatch movieMatch = new MovieMatch();
			movieMatch.setTitle(movie.getTitle());
			movieMatch.setDescription(movie.getDescription());
			movieMatch.setMatch(match);

			matches.add(movieMatch);
		}
		sortBySimilarity(matches);
		return topKMatches(matches, 5);

	}

	public List<MovieMatch> similarMovies(String title) {
		Movie selectedMovie = findMovie(title);
		List<MovieMatch> matches = new ArrayList<>();

		for (Movie movie : movies) {
			if (movie.getTitle().equalsIgnoreCase(title)) {
				continue;
			}

			double similarity = cosineSimilarity(selectedMovie.getEmbedd(), movie.getEmbedd());

			MovieMatch match = new MovieMatch();

			match.setTitle(movie.getTitle());
			match.setDescription(movie.getDescription());
			match.setMatch(similarity);

			matches.add(match);
		}
		sortBySimilarity(matches);
		return topKMatches(matches, 3);
	}

	private Movie findMovie(String title) {
		for (Movie movie : movies) {
			if (movie.getTitle().equalsIgnoreCase(title)) {
				return movie;
			}
		}

		throw new IllegalArgumentException("Movie not found: " + title);
	}

	private double cosineSimilarity(float[] a, float[] b) {
		double dotProduct = 0.0;
		double normA = 0.0;
		double normB = 0.0;

		for (int i = 0; i < a.length; i++) {
			dotProduct += (a[i] * b[i]);
			normA += (a[i] * a[i]);
			normB += (b[i] * b[i]);
		}

		if (normA == 0 || normB == 0) {
			return 0.0;
		}

		return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
	}

	private void sortBySimilarity(List<MovieMatch> matches) {
		Collections.sort(matches, (first, second) -> Double.compare(second.getMatch(), first.getMatch()));
	}

	private List<MovieMatch> topKMatches(List<MovieMatch> matches, int limit) {

		List<MovieMatch> topMatches = new ArrayList<>();

		int numberOfMatches = Math.min(limit, matches.size());

		for (int i = 0; i < numberOfMatches; i++) {
			topMatches.add(matches.get(i));
		}

		return topMatches;
	}

}
