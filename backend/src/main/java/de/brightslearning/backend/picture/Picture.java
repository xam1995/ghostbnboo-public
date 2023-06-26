package de.brightslearning.backend.picture;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter //TODO: nur notwendige getter und setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Picture {
    @Id
    @GeneratedValue
    private Integer id;
    private Integer listingId;
    private String url;
    private Integer order;


    @Override
    public String toString() {
        return "Picture{" +
                "id=" + id +
                ", listing_id=" + listingId +
                ", url='" + url + '\'' +
                ", order=" + order +
                '}';
    }
}
