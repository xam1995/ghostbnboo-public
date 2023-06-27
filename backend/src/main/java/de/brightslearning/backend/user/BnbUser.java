package de.brightslearning.backend.user;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;
import org.hibernate.validator.constraints.UniqueElements;


@Getter //TODO: nur benötigte Getter und Setter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class BnbUser {
    @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(max = 100)
    @Pattern(regexp = "[A-Za-z ]+", message = "Invalid name")
    private String firstName;

    @NotBlank
    @Size(max = 100)
    @Pattern(regexp = "[A-Za-z ]+", message = "Invalid name")
    private String lastName;

    @NotBlank
    @Size(max = 30)
   @Column(unique = true)
    private String userName;

    @NotBlank
    @Email
    private String mail;

    @NotBlank
    @Size(min=5, max=20, message = "Password must be between 5 and 20 characters long")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$", message = "Password must contain at least one lowercase letter, one uppercase letter, and one digit")
    private String password;

    private boolean isHost;

    @Size(max=3000, message = "maximum length = 3000 characters")
    private String profileText;

    @URL(message = "invalid URL")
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
