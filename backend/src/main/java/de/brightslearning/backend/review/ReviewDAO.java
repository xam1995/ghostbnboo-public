package de.brightslearning.backend.review;

import org.springframework.data.repository.CrudRepository;

public interface ReviewDAO extends CrudRepository<Review, Integer> {
}
