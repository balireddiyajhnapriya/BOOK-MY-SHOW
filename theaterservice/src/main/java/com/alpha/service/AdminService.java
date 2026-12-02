package com.alpha.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.dto.CreateMovieDto;
import com.alpha.dto.ResponseStructure;
import com.alpha.dto.UpdateMovieDto;
import com.alpha.entity.Movie;
import com.alpha.exception.MovieAlreadyExistsException;
import com.alpha.exception.MovieNotFoundException;
import com.alpha.repository.MovieRepository;

@Service
public class AdminService {

    @Autowired
    private MovieRepository movieRepository;

    public ResponseEntity<ResponseStructure<Movie>> createMovie(CreateMovieDto info) {

        Optional<Movie> movieOptional =
                movieRepository.findByTitle(info.getTitle());

        if (movieOptional.isPresent()) {
            throw new MovieAlreadyExistsException();
        }

        Movie movie = new Movie();

        movie.setTitle(info.getTitle());
        movie.setDescription(info.getDescription());
        movie.setCast(info.getMoviecast());
        movie.setDuration(info.getDuration());
        movie.setLanguages(info.getLanguages());

        Movie savedMovie = movieRepository.save(movie);

        ResponseStructure<Movie> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.CREATED.value());
        response.setMessage("MOVIE CREATED SUCCESSFULLY");
        response.setData(savedMovie);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

	public ResponseEntity<ResponseStructure<Movie>> findMovieById(long id) {
		Movie movie = movieRepository.findById(id).orElseThrow(()-> new MovieNotFoundException("movie not found with the id"+id));
		ResponseStructure<Movie> responsestructure = new ResponseStructure<Movie>();
		  responsestructure.setStatuscode(HttpStatus.OK.value());
		    responsestructure.setMessage("Movie FOUND SUCCESSFULLY");
		    responsestructure.setData(movie);

		return new ResponseEntity<>(responsestructure,HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<String>> deleteMovieById(long id) {
		Movie movie = movieRepository.findById(id).orElseThrow(()-> new MovieNotFoundException("movie not found with the id"+id));
		ResponseStructure<String> responsestructure = new ResponseStructure<String>();
		movieRepository.delete(movie);
		  responsestructure.setStatuscode(HttpStatus.OK.value());
		    responsestructure.setMessage("MOVIE DELETED SUCCESSFULLY");
		    responsestructure.setData("Movie ID:"+id);

		return new ResponseEntity<>(responsestructure,HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<List<Movie>>> findAllMovies() {

	    List<Movie> movies = movieRepository.findAll();

	    if (movies.isEmpty()) {
	        throw new MovieNotFoundException("No movies found");
	    }
 
	    ResponseStructure<List<Movie>> response = new ResponseStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("ALL MOVIES FETCHED SUCCESSFULLY");
	    response.setData(movies);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	

public ResponseEntity<ResponseStructure<Movie>> updateMovie(
        Long movieid, UpdateMovieDto dto) {

    Optional<Movie> optional =
            movieRepository.findById(movieid);

    if (optional.isPresent()) {

        Movie movie = optional.get();

        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setCast(dto.getCast());
        movie.setDuration(dto.getDuration());
        movie.setLanguages(dto.getLanguages());

        Movie updatedMovie = movieRepository.save(movie);

        ResponseStructure<Movie> response =
                new ResponseStructure<>();

        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("MOVIE DETAILS UPDATED SUCCESSFULLY");
        response.setData(updatedMovie);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    throw new RuntimeException(
            "Movie not found with ID: " + movieid);
}

    public ResponseEntity<ResponseStructure<List<Movie>>> searchMovie(String name) {
        List<Movie> movies =movieRepository.findByTitleContainingIgnoreCase(name);

        if (movies.isEmpty()) {
            throw new RuntimeException(
                    "No movies found with name: " + name);
        }
        ResponseStructure<List<Movie>> response = new ResponseStructure<>();
        response.setStatuscode(HttpStatus.OK.value());
        response.setMessage("MOVIES FOUND SUCCESSFULLY");
        response.setData(movies);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}