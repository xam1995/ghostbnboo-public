package de.brightslearning.backend.user;

import com.fasterxml.jackson.annotation.JsonTypeId;

import lombok.*;


@Getter //TODO: nur benötigte Getter und Setter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//@RequiredArgsConstructor TODO: bei Lust und Laune nachsehen
public class User {

    private Integer id;
    private String firstName;
    private String lastName;
    private String mail;
    private String password;
    private boolean isHost;
    private String profileText;
    private String picture;


    //constructor without id
    public User(String firstName, String lastName, String mail, String password, boolean isHost, String profileText, String picture) {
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
        return "User{" +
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
