package de.brightslearning.backend.picture;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PictureService {
    List<Picture> fakePictureList;
    private PictureService pictureService;

    @PostConstruct
    public void setup(){
        fakePictureList = new ArrayList<>(List.of(
                new Picture(1,1,"google.com", 3),
                new Picture(2, 1, "wer das liest ist doof", 2)
        ));

    }

    public Picture savePicture(Picture picture){
        this.fakePictureList.add(picture);
        return picture;
    }

    public Picture deletePicture(Integer id){
        this.fakePictureList.remove(id-1);
        return fakePictureList.get(id-1);
    }

    public List<Picture> findAll(){
        return this.fakePictureList;
    }

    public Picture findById(Integer id){
        return this.fakePictureList.stream().filter(picture -> picture.getId().equals(id)).toList().get(0);
    }
}
