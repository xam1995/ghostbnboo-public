package de.brightslearning.backend.messages;

import de.brightslearning.backend.listing.Listing;
import de.brightslearning.backend.user.BnbUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;


import java.sql.Timestamp;

@NoArgsConstructor
@AllArgsConstructor
@Getter //TODO nur notwendige Getter und Setter
@Setter
@Entity
public class Message {
    @Id
    @GeneratedValue
    private Integer id;

    @NotNull
    @OneToOne
    @JoinColumn(name = "listing_id")
    private Listing listing;

    @NotNull
    @OneToOne
    @JoinColumn(name = "sender_id")
    private BnbUser sender;

    @NotNull
    @OneToOne
    @JoinColumn(name = "receiver_id")
    private BnbUser receiver;

    @NotNull
    @Size(max = 1000)
    private String messageText;
    @NotNull
    private Timestamp timestamp;


    @Override
    public String toString() {
        return "Message{" +
                "id=" + id +
                ", listingId=" + listing +
                ", senderId=" + sender +
                ", receiverId=" + receiver +
                ", messageText='" + messageText + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
