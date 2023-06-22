package de.brightslearning.backend.picture;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PictureController {

    private PictureService pictureService;


    @Autowired
    public PictureController(PictureService pictureService) {
        this.pictureService = pictureService;

    }




    @GetMapping("/api/pictures")
    public List<Picture> showPictures(){
        return this.pictureService.findAll();
    }


    @GetMapping("/api/pictures/{id}")
    public Picture showPicture(@PathVariable(name="id") Integer id){
        return this.pictureService.findById(id);
    }

    @PostMapping("/api/pictures")
    public Picture postPicture(@RequestBody Picture newPicture){
        return this.pictureService.savePicture(newPicture);
    }

     @PutMapping("/api/pictures/{id}")
    public Picture updatePicture(@RequestBody Picture updatedPicture, @PathVariable(name = "id") Integer id){
        return this.pictureService.savePicture(updatedPicture);
     }

     @DeleteMapping("/api/pictures/{id}")
    public Picture deletePicture(@PathVariable(name="id") Integer id){

        return this.pictureService.deletePicture(id-1);
     }



}
