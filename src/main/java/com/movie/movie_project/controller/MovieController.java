package com.movie.movie_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.movie.movie_project.model.Movie;
import com.movie.movie_project.service.MovieService;

@Controller
public class MovieController {
	@Autowired
	MovieService movieService;
	@GetMapping("/")
	public String loadHome() {
		return "home";
	}
	
	@GetMapping("/add")
	public String loadInsert() {
		return "insert";
	}
	
	@PostMapping("/addMovie")
	public String addMovie(@ModelAttribute Movie movie) {
		movieService.add(movie);
		return "home";
	}
	@GetMapping("/view")
	public String viewMovie(ModelMap modelMap) {
		modelMap.put("movies", movieService.viewMovie());
		return "fetch";
	}
}
