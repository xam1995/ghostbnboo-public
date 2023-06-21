package de.brightslearning.backend.picture;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter //TODO: nur notwendige getter und setter
@NoArgsConstructor
@AllArgsConstructor
public class Picture {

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
