package com.vector.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vector.dto.MovieMatch;
import com.vector.service.MovieRecommendationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/movies")
@Slf4j
@RequiredArgsConstructor
@CrossOrigin("*")
public class MovieRecommendationController {
	private final MovieRecommendationService recommendationService;

	@GetMapping("/search")
	public List<MovieMatch> search(@RequestParam String query) {
		try {
			return recommendationService.search(query);
		} catch (Exception e) {
			log.error("Error occured while searching,{}", e);
		}
		return List.of();
	}

	@GetMapping("/{title}/similar")
	public List<MovieMatch> similarMovies(@PathVariable String title) {
		return recommendationService.similarMovies(title);
	}

}
