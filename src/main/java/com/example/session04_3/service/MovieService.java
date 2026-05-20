package com.example.session04_3.service;

import com.example.session04_3.model.entity.Movie;

import java.util.List;

public interface MovieService
{
    List<Movie> findByDirector(String director);
    Movie findById(long id);
}
