package com.example.session04_3.service.impl;

import com.example.session04_3.model.entity.Movie;
import com.example.session04_3.repository.MovieRepository;
import com.example.session04_3.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class MovieServiceImpl implements MovieService {
    @Autowired
    private MovieRepository movieRepository;

    @Override
    public List<Movie> findByDirector(String director) {
        return movieRepository.findByDirectorContaining(director);
    }

    @Override
    public Movie findById(long id) {
        return movieRepository.findById(id).orElseThrow(()->new NoSuchElementException("không tìm thấy id"));
    }
}
