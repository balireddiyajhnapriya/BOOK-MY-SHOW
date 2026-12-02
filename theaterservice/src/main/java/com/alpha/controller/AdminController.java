package com.alpha.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alpha.dto.CreateMovieDto;
import com.alpha.dto.ResponseStructure;
import com.alpha.dto.UpdateMovieDto;
import com.alpha.entity.Movie;
import com.alpha.service.AdminService;


@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminservice;

    @PostMapping("/createmovie")
    public ResponseEntity<ResponseStructure<Movie>> createMovie(
            @RequestBody CreateMovieDto info) {

        return adminservice.createMovie(info);
    }
    @GetMapping("/movie/find")
    public ResponseEntity<ResponseStructure<Movie>> findMovie(@RequestParam long id){
    	 return adminservice.findMovieById(id);
    }
    @DeleteMapping("/movie/delete")
    public ResponseEntity<ResponseStructure<String>> deleteMovie(@RequestParam long id) {
    	return adminservice.deleteMovieById(id);
    }
    @GetMapping("/movie/findall")
    public ResponseEntity<ResponseStructure<List<Movie>>> findallMovies() {
    	return adminservice.findAllMovies();
    }


@PutMapping("/movie/update")
public ResponseEntity<ResponseStructure<Movie>> updateMovie(
        @RequestParam long movieid,
        @RequestBody UpdateMovieDto dto) {

    return adminservice.updateMovie(movieid, dto);
}


    @GetMapping("/movie/search")
    public ResponseEntity<ResponseStructure<List<Movie>>> searchMovie(
            @RequestParam String name) {

        return adminservice.searchMovie(name);
    }

}