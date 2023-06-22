package de.brightslearning.backend.review;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReviewService {

    private List<Review> fakeReviews = new ArrayList<>();

    @PostConstruct
    private void setup() {
        fakeReviews = new ArrayList<>(List.of(
                new Review(1, "Hello", 5, "I love it", 1, 1, false),
                new Review(2, "Hello2", 5, "I love it2", 1, 1, false)
        ));
    }

    public List<Review> findAll() {
        return fakeReviews;
    }

    public Review findById(Integer id) {
        return fakeReviews.get(id - 1);
    }

    public Review save(Review newReview) {
        newReview.setId(fakeReviews.size());
        fakeReviews.add(newReview);
        return newReview;
    }

    public Review delete(Integer id) {
        Review deletedReview = new Review();

        for (int i = 0; i < fakeReviews.size(); i++) {
            if (fakeReviews.get(i).getId().equals(id)) {
                deletedReview = fakeReviews.get(i);
                fakeReviews.remove(deletedReview);
            }
        }

        return deletedReview;
    }
}
