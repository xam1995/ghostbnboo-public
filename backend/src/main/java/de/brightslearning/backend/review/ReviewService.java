package de.brightslearning.backend.review;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private ReviewDAO reviewDAO;

    @Autowired
    public ReviewService(ReviewDAO reviewDAO) {
        this.reviewDAO = reviewDAO;
    }


    public List<Review> findAll() {
        return this.reviewDAO.findAll();
    }

    public List<Review> findByUserId(Integer id) {
        return this.reviewDAO.findByUserId(id);
    }

    public List<Review> findByListingId(Integer id) {
        return this.reviewDAO.findByListingId(id);
    }


    public Review findById(Integer id) {
        return this.reviewDAO.findById(id).orElse(null);
    }

    public Review save(Review newReview) {
        this.reviewDAO.save(newReview);
        return newReview;
    }

    public Review delete(Integer id) {
        Review deletedReview = this.reviewDAO.findById(id).orElse(null);
        this.reviewDAO.deleteById(id);
        return deletedReview;
    }
}
