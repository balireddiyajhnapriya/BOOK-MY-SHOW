package com.alpha.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long>{

	Optional<Movie> findByTitle(String title);

	List<Movie> findByTitleContainingIgnoreCase(String moviename);
	
}
