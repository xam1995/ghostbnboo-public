package de.brightslearning.backend.ad;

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
public class Ad {

    @Id
    @GeneratedValue
    private Integer id;
    private String title;
    private String description;
    private String image;
    private Integer listingId;

}
