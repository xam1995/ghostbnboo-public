package de.brightslearning.backend.messages;

import lombok.*;

import java.sql.Timestamp;

@NoArgsConstructor
@AllArgsConstructor //TODO id ausschließen
@Getter //TODO nur notwendige Getter und Setter
@Setter
public class Messages {

    private Integer id;
    private Integer listingId;
    private Integer senderId;
    private Integer receiverId;
    private String messageText;
    private Timestamp timestamp;


    @Override
    public String toString() {
        return "Messages{" +
                "id=" + id +
                ", listingId=" + listingId +
                ", senderId=" + senderId +
                ", receiverId=" + receiverId +
                ", messageText='" + messageText + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
