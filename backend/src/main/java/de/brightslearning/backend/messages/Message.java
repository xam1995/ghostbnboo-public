package de.brightslearning.backend.messages;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;



import java.sql.Timestamp;

@NoArgsConstructor
@AllArgsConstructor
@Getter //TODO nur notwendige Getter und Setter
@Setter
@Entity
public class Message  {
    @Id
    @GeneratedValue
    private Integer id;
    @NotNull
    private Integer listingId;
    @NotNull
    private Integer senderId;
    @NotNull
    private Integer receiverId;
    @NotNull
    @Size(max = 1000)
    private String messageText;
    @NotNull
    private Timestamp timestamp;


    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", listingId=" + listingId +
                ", senderId=" + senderId +
                ", receiverId=" + receiverId +
                ", messageText='" + messageText + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
