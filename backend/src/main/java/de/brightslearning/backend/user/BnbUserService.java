package de.brightslearning.backend.user;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BnbUserService {

    private BnbUserDAO userDAO;

   @Autowired
    public BnbUserService(BnbUserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public BnbUser saveUser(BnbUser bnbUser){
        this.userDAO.save(bnbUser);
        return bnbUser;
    }

    public BnbUser deleteUserById(Integer id){
       this.userDAO.deleteById(id);
       return this.userDAO.findById(id).orElse(null);
    }

    public List<BnbUser> findAll(){
        return this.userDAO.findAll();
    }

    public BnbUser findById(Integer id){
        return this.userDAO.findById(id).orElse(null);
    }

    public BnbUser findUserByUsername(String username){
        return this.userDAO.findBnbUsersByUserName(username);
    }

    public BnbUser findUserByPassword(String password){
       return this.userDAO.findBnbUsersByPassword(password);
    }
}
