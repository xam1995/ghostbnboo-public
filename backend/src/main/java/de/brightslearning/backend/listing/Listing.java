package de.brightslearning.backend.listing;


import de.brightslearning.backend.user.BnbUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Listing {

    @Id
    @GeneratedValue
    private Integer id;

    @NotNull
    @Size(max = 100)
    private String address;
    @NotNull
    @Size(max = 100)
    private String title;

    @Size(max = 1000)
    @NotEmpty
    private String description;

    @URL(message = "Not a valid URL")
    private String image;

    private Integer userId;

    @Min(value = 1)
    @Max(value = 1000000)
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

