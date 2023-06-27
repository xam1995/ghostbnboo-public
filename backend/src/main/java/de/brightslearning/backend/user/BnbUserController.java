package de.brightslearning.backend.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BnbUserController {



    private BnbUserService bnbUserService;

    @Autowired
    public BnbUserController(BnbUserService bnbUserService) {
        this.bnbUserService = bnbUserService;
    }


    @GetMapping("/api/users")
    public List<BnbUser> getUserList(){
        return this.bnbUserService.findAll();
    }


    @GetMapping ("/api/users/{id}")
    public BnbUser getUserById(@PathVariable Integer id){
        return this.bnbUserService.findById(id) ;
    }

    @PostMapping("/api/users/login")
    public BnbUser getUserByUsernameAndPassword(@PathVariable String username, @PathVariable String password){
        return this.bnbUserService.findUserByUsernameAndPassword(username, password);
    }

    @PostMapping("/api/users")
    public BnbUser createUser(@RequestBody BnbUser newBnbUser){
        return bnbUserService.saveUser(newBnbUser);

    }

    @PutMapping("/api/users/{id}")
    public BnbUser updateUser(@PathVariable Integer id, @RequestBody BnbUser updatedBnbUser){
        return bnbUserService.saveUser(updatedBnbUser);
    }

    @DeleteMapping("/api/users/{id}")
    public BnbUser deleteUser(@PathVariable Integer id){

        return bnbUserService.deleteUserById(id);
    }

}


