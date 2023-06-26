package de.brightslearning.backend.review;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Review {
    @Id
    @GeneratedValue
    private Integer id;
    private String title;
    private Integer rating;
    private String comment;
    private Integer listingId;
    private Integer userId;
    private Boolean isEdited;
}
