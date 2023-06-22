package de.brightslearning.backend.picture;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PictureController {
    @GetMapping("/api/pictures")
    public List<Picture> showPictures(){
        return new ArrayList<>(List.of(
             new Picture(1, 1, "1234", 1),
             new Picture(1,1,"2334", 2)
        ));
    }


    @GetMapping("/api/pictures/{id}")
    public Picture showPicture(@PathVariable(name="id") Integer id){
        return new Picture(1, 1, "1234", 1);
    }

    @PostMapping("/api/pictures")
    public Picture postPicture(@RequestBody Picture newPicture){
        return newPicture;
    }

     @PutMapping("/api/pictures/{id}")
    public Picture updatePicture(@RequestBody Picture updatedPicture, @PathVariable(name = "id") Integer id){
        return updatedPicture;
     }

     @DeleteMapping("/api/pictures/{id}")
    public Picture deletePicture(@PathVariable(name="id") Integer id){
        Picture deletablePicture=new Picture(3, 1, "589", 3);
        return deletablePicture;
     }



}
