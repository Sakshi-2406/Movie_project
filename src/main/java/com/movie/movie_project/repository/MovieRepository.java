package com.movie.movie_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.movie_project.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long>{

}
