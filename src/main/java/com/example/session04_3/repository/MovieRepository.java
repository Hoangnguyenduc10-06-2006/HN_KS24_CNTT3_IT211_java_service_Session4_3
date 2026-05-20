package com.example.session04_3.repository;

import com.example.session04_3.model.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByDirectorContaining(String director);
}
