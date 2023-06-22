package de.brightslearning.backend.user;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {



    private UserService userService;

    @Autowired
    public UserController( UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/api/users")
    public List<User> getUserList(){
        return this.userService.findAll();
    }


    @GetMapping ("/api/users/{id}")
    public User getUserById(@PathVariable Integer id){
        return this.userService.findById(id) ;
    }

    @PostMapping("/api/users")
    public User createUser(@RequestBody User newUser){
        return userService.saveUser(newUser);

    }

    @PutMapping("/api/users/{id}")
    public User updateUser(@PathVariable Integer id, @RequestBody User updatedUser){
        return userService.saveUser(updatedUser);
    }

    @DeleteMapping("/api/users/{id}")
    public User deleteUser(@PathVariable Integer id){

        return userService.deleteUser(id-1);
    }

}
