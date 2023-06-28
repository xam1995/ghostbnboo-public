package de.brightslearning.backend.listing;


import de.brightslearning.backend.user.BnbUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;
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
    //@Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Special characters forbidden")
    private String address;
    @NotNull
    @Size(max = 100)
    //@Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Special characters forbidden")
    private String title;

    @Size(max = 1000)
    @NotEmpty
    private String description;

    @URL(message = "Not a valid URL")
    private String image;

    @OneToOne
    @JoinColumn(name = "user_id")
    private BnbUser user;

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
                ", userId=" + user +
                ", price=" + price +
                '}';
    }
}

