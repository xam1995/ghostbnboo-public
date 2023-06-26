package de.brightslearning.backend.listing;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Special characters forbidden")
    private String address;
    @NotNull
    @Size(max = 100)
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Special characters forbidden")
    private String title;

    @Size(max = 1000)
    @NotEmpty
    private String description;

    @URL(message = "Not a valid URL")
    private String image;
    @Column(unique = true)
    @Min(value = 1)
    private Integer userId;
    @Pattern(regexp = "\\d+", message = "You must not enter anything but numbers")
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

