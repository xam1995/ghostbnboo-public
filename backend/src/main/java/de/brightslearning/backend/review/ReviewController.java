package de.brightslearning.backend.review;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ReviewController {

    private ReviewService reviewService;

    @Autowired
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping("/api/reviews")
    public List<Review> showReviews() {
        return reviewService.findAll();
    }

    @GetMapping("/api/reviews/{id}")
    public Review showReview(@PathVariable(name = "id") Integer id) {
        return reviewService.findById(id);
    }

    @GetMapping("/api/reviews/u/{id}")
    public List<Review> showReviewForUser(@PathVariable(name = "id") Integer id) {
        return reviewService.findByUserId(id);
    }

    @GetMapping("/api/reviews/l/{id}")
    public List<Review> showReviewForListing(@PathVariable(name = "id") Integer id) {
        return reviewService.findByListingId(id);
    }

    @PostMapping("/api/reviews")
    public Review postReview(@RequestBody Review newReview){
        return reviewService.save(newReview);
    }

    @PutMapping("/api/reviews/{id}")
    public Review updateReview(@RequestBody Review updatedReview, @PathVariable(name = "id") Integer id){
        return reviewService.save(updatedReview);
    }

    @DeleteMapping("/api/reviews/{id}")
    public Review deleteReview(@PathVariable(name = "id") Integer id){
        return reviewService.delete(id);
    }
}
