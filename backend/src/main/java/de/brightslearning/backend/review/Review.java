package de.brightslearning.backend.review;

import de.brightslearning.backend.listing.Listing;
import de.brightslearning.backend.user.BnbUser;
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

    @OneToOne
    @JoinColumn(name = "listing_id")
    private Listing listing;

    @OneToOne
    @JoinColumn(name = "user_id")
    private BnbUser user;

    private Boolean isEdited;
}
