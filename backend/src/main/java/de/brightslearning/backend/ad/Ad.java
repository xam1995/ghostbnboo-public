package de.brightslearning.backend.ad;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ad {

    private Integer id;
    private String title;
    private String description;
    private String image;
    private Integer listing_id;


}
