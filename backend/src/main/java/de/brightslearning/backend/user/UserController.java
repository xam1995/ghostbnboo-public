package de.brightslearning.backend.user;

import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {


    List<User> userList = new ArrayList<>();
    @PostConstruct
    public List<User> fakeUser(){

        userList.add(new User(1, "Maurits", "d'Anjou", "manjou@gmail.com", "geheim", true, "Hey party ppl", "url12345"));
        userList.add(new User(2, "Leonie", "d'Anjou", "manjou@gmail.com", "geheim", true, "Hey party ppl", "url12345"));
        return userList;

    }

    @GetMapping("/api/users")
    public List<User> getUserList(){
        return userList;
    }


    @GetMapping ("/api/users/{id}")
    public User getUserById(@PathVariable Integer id){
        return userList.get(id-1);
    }

    @PostMapping("/api/users")
    public User createUser(@RequestBody User newUser){

       return newUser;
    }

    @PutMapping("/api/users/{id}")
    public User updateUser(@PathVariable Integer id, @RequestBody User updatedUser){
        updatedUser.setPassword("sehr geheim");
       return updatedUser;
    }

    @DeleteMapping("/api/users/{id}")
    public User deleteUser(@PathVariable Integer id){

       return userList.remove(id-1);
    }

}
