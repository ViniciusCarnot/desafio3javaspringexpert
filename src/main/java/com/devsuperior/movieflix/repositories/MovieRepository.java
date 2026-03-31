package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query("SELECT obj FROM Movie obj JOIN FETCH obj.genre WHERE obj.id = :id")
    Optional<Movie> findById(Long id);

    @Query("SELECT obj FROM Movie obj WHERE (:genreId IS NULL OR obj.genre.id = :genreId)")
    Page<Movie> findByGenre(Pageable pageable, Long genreId);

}
