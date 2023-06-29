package de.brightslearning.backend.review;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ReviewDAO extends CrudRepository<Review, Integer> {
    List<Review>findAll();

    List<Review> findByUserId(Integer id);
    List<Review> findByListingId(Integer id);
}
