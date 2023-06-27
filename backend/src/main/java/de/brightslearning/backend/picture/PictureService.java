package de.brightslearning.backend.picture;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PictureService {

    private PictureDAO pictureDAO;

   @Autowired
    public PictureService(PictureDAO pictureDAO) {
        this.pictureDAO = pictureDAO;
    }



    public Picture savePicture(Picture picture){
        this.pictureDAO.save(picture);
        return picture;
    }

    public Picture deletePictureById(Integer id){
       this.pictureDAO.deleteById(id);
        return this.pictureDAO.findById(id).orElse(null);

    }

    public List<Picture> findAll(){
        return this.pictureDAO.findAll();
    }

    public Picture findById(Integer id){
        return this.pictureDAO.findById(id).orElse(null);
    }
}
