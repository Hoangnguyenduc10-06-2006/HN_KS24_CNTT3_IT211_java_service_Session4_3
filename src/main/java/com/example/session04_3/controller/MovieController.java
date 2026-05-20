package com.example.session04_3.controller;

import com.example.session04_3.model.dto.resquest.ApiDataResponse;
import com.example.session04_3.model.entity.Movie;
import com.example.session04_3.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Movie>> getMoviesDetail(@PathVariable Long id){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "lấy dữ liệu thành công",
                movieService.findById(id),
                HttpStatus.OK
                ),HttpStatus.OK
        );
    }
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Movie>>> getMovieByDirextor(@RequestParam String dirextor){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "lấy dữ liệu thành công",
                movieService.findByDirector(dirextor),
                HttpStatus.OK
        ),HttpStatus.OK
        );
    }
}
