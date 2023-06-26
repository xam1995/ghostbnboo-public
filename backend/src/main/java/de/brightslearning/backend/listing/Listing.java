package de.brightslearning.backend.listing;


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
public class Listing {
    @Id
    @GeneratedValue
    private Integer id;
    private String address;
    private String title;
    private String description;
    private String image;
    private Integer userId;
    private Integer price;


    @Override
    public String toString() {
        return "Listing{" +
                "id=" + id +
                ", address='" + address + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", image='" + image + '\'' +
                ", userId=" + userId +
                ", price=" + price +
                '}';
    }
}

