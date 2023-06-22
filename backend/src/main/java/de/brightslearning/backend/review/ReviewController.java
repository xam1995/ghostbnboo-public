package de.brightslearning.backend.review;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ReviewController {

    @GetMapping("/api/reviews")
    public List<Review> showReviews() {
        return new ArrayList<>(List.of(
                new Review(1, "Hello", 5, "I love it", 1, 1, false),
                new Review(2, "Hello2", 5, "I love it2", 1, 1, false)

                ));
    }

    @GetMapping("/api/reviews/{id}")
    public Review showReview(@PathVariable(name = "id") Integer id) {

        return new Review(1, "Hello", 5, "I love it", 1, 1, false);
    }

    @PostMapping("/api/reviews")
    public Review postReview(@RequestBody Review newReview){
        return newReview;
    }

    @PutMapping("/api/reviews/{id}")
    public Review updateReview(@RequestBody Review updatedReview, @PathVariable(name = "id") Integer id){
        return updatedReview;
    }

    @DeleteMapping("/api/reviews/{id}")
    public Review deleteReview(@PathVariable(name = "id") Integer id){

        Review deletableReview = new Review(1, "Hello", 5, "I love it", 1, 1, false);
        return deletableReview;
    }
}
