package de.brightslearning.backend.messages;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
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
    private Integer listingId;
    private Integer senderId;
    private Integer receiverId;
    private String messageText;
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
