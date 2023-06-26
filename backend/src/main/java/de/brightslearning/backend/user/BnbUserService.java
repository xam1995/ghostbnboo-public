package de.brightslearning.backend.user;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class BnbUserService {
    private List<BnbUser> fakeBnbUserList;

    @PostConstruct
    private void setup(){
        BnbUser fakeHost = new BnbUser(1, "Leonie",
                "Bonjour", "hello@gmx.de",
                "password", true,
                "kikerikiii", "ljlk");

        BnbUser fakeGuest = new BnbUser(2, "Baguette",
                "Bonjour", "hello@gmx.de",
                "le fromage", false,
                "oui oui", "ljlk");

        this.fakeBnbUserList.addAll(List.of(fakeGuest, fakeHost));
    }

    public BnbUser saveUser(BnbUser bnbUser){
        this.fakeBnbUserList.add(bnbUser);
        return bnbUser;

    }

    public BnbUser deleteUser(Integer id){
        this.fakeBnbUserList.remove(id-1);
        return fakeBnbUserList.get(id-1);
    }

    public List<BnbUser> findAll(){
        return this.fakeBnbUserList;
    }

    public BnbUser findById(Integer id){
        return this.fakeBnbUserList.stream().filter(bnbUser -> bnbUser.getId().equals(id)).toList().get(0);
    }
}
