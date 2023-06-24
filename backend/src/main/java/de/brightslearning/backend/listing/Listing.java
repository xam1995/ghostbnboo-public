package de.brightslearning.backend.listing;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Listing {
    private Integer id;
    private String address;
    private String title;
    private String description;
    private String image;
    private Integer userId;
    private Integer price;
}

