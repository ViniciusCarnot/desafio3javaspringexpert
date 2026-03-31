package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
    private final AuthService authService;

    public ReviewService(ReviewRepository reviewRepository, MovieRepository movieRepository, UserService userService, AuthService authService) {
        this.reviewRepository = reviewRepository;
        this.movieRepository = movieRepository;
        this.authService = authService;
    }

    @Transactional
    public ReviewDTO insert(ReviewDTO dtoRequest) {

        Review review = new Review();
        review.setText(dtoRequest.getText());

        Movie movie = movieRepository.getReferenceById(dtoRequest.getMovieId());

        review.setMovie(movie);

        User user = authService.authenticated();

        review.setUser(user);

        return new ReviewDTO(reviewRepository.save(review));

    }

}
