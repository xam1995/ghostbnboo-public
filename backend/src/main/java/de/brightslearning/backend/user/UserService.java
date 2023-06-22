package de.brightslearning.backend.user;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UserService {
    private List<User> fakeUserList;

    @PostConstruct
    private void setup(){
        User fakeHost = new User(1, "Leonie",
                "Bonjour", "hello@gmx.de",
                "password", true,
                "come in and find out", "ljlk");

        User fakeGuest = new User(2, "Baguette",
                "Bonjour", "hello@gmx.de",
                "le fromage", false,
                "oui oui", "ljlk");

        this.fakeUserList.addAll(List.of(fakeGuest, fakeHost));
    }

    public User saveUser(User user){
        this.fakeUserList.add(user);
        return user;

    }

    public User deleteUser(Integer id){
        this.fakeUserList.remove(id-1);
        return fakeUserList.get(id-1);
    }

    public List<User> findAll(){
        return this.fakeUserList;
    }

    public User findById(Integer id){
        return this.fakeUserList.stream().filter(user -> user.getId().equals(id)).toList().get(0);
    }
}
