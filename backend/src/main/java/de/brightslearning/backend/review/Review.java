package de.brightslearning.backend.review;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
    @NotNull
    @Size(max = 50)
    private String title;
    @NotNull
    @Min(value = 1)
    @Max(value = 5)
    private Integer rating;
    @NotNull
    @Size(max = 500)
    private String comment;
    @NotNull
    private Integer listingId;
    @NotNull
    @Column(unique = true)
    private Integer userId;
    private Boolean isEdited;

    public Review(String title, Integer rating, String comment, Integer listingId, Integer userId, Boolean isEdited) {
        this.title = title;
        this.rating = rating;
        this.comment = comment;
        this.listingId = listingId;
        this.userId = userId;
        this.isEdited = isEdited;
    }
}
