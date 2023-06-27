package de.brightslearning.backend.user;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface BnbUserDAO extends CrudRepository<BnbUser, Integer> {
    List<BnbUser> findAll();
    BnbUser findBnbUsersByUserName(String username);

    BnbUser findBnbUsersByPassword(String password);
}
