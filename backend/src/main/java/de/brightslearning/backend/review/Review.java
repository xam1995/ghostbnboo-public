package de.brightslearning.backend.review;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Review {
    private Integer id;
    private String title;
    private Integer rating;
    private String comment;
    private Integer listing_id;
    private Integer user_id;
    private Boolean isEdited;
}
