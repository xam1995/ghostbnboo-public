package de.brightslearning.backend.picture;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

@Getter
@Setter //TODO: nur notwendige getter und setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Picture {
    @Id
    @GeneratedValue
    private Integer id;

    @NotNull(message = "ID can't be null")
    @Min(value = 1, message = "ID must be greater than or equal to 1")
    private Integer listingId;

   @URL(message = "invalid URL")
    private String url;

  //  @NotNull(message = "ID can't be null")
    //@Min(value= 1, message = "ID must be greater or equal to 1")
    //@Max(value = 3, message = "ID must be lower or equal to 3")
    //private Integer order;


    @Override
    public String toString() {
        return "Picture{" +
                "id=" + id +
                ", listing_id=" + listingId +
                ", url='" + url + '\'' +
             //   ", order=" + order +
                '}';
    }

    public Picture(Integer listingId, String url) {
        this.listingId = listingId;
        this.url = url;
    }
}
