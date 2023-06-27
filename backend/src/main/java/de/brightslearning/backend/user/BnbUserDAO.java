package de.brightslearning.backend.user;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface BnbUserDAO extends CrudRepository<BnbUser, Integer> {
    List<BnbUser> findAll();
    BnbUser findBnbUsersByUserNameAAndPassword(String username, String password);


}
