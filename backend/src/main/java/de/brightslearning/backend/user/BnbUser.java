package de.brightslearning.backend.user;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;


@Getter //TODO: nur benötigte Getter und Setter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor TODO: bei Lust und Laune nachsehen
@Entity
public class BnbUser {
    @Id
    @GeneratedValue
    private Integer id;
    private String firstName;
    private String lastName;
    private String mail;
    private String password;
    private boolean isHost;
    private String profileText;
    private String picture;


    //constructor without id
    public BnbUser(String firstName, String lastName, String mail, String password, boolean isHost, String profileText, String picture) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.mail = mail;
        this.password = password;
        this.isHost = isHost;
        this.profileText = profileText;
        this.picture = picture;
    }

    @Override
    public String toString() {
        return "BnbUser{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", mail='" + mail + '\'' +
                ", password='" + password + '\'' +
                ", isHost=" + isHost +
                ", profileText='" + profileText + '\'' +
                ", picture='" + picture + '\'' +
                '}';
    }
}
