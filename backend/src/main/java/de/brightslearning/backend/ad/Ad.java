package de.brightslearning.backend.ad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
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
public class Ad {

    @Id
    @GeneratedValue
    private Integer id;
    @NotNull
    @Size(max = 50)
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Special characters forbidden")
    private String title;
    @Size(max = 1000)
    @NotEmpty
    private String description;
    @URL(message = "Not a valid URL")
    private String image;
    @Column(unique = true)
    private Integer listingId;

    @Override
    public String toString() {
        return "Ad{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", image='" + image + '\'' +
                ", listingId=" + listingId +
                '}';
    }
}
