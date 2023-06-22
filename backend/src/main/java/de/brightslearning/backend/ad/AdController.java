package de.brightslearning.backend.ad;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class AdController {
    @GetMapping("/api/ads/{id}")
    public Ad showAd(@PathVariable Integer id){
        Ad ad = new Ad(4, "Titöl", "Beschreibung", "img-link", 51);
        return ad;
    }

    @GetMapping("/api/ads/{id}")
    public List<Ad> showAdList(@PathVariable Integer id){
        List<Ad> response = new ArrayList<>(List.of(
                new Ad(2, "blabla", "hkjhrsfuih", "imglink", 50),
                new Ad(3, "dsfsf", "sdfsfr", "ahjjjrdb", 51)
        ));
        return response;
    }

    @PostMapping("/api/ads")
    public Ad createAd(@RequestBody Ad ad){
        return ad;
    }

    @DeleteMapping("/api/ads/{id}")
    public Ad deleteAd(@PathVariable Integer id){
        Ad deleteAd = new Ad(99, "vkajhd", "sdfsdfg", "sdfsdf", 55);
        return deleteAd;
    }

    @PutMapping("/api/ads/{id}")
    public Ad updateAd(@PathVariable Integer id, @RequestBody Ad updatedAd){
        updatedAd.setDescription("UPDATED! MUCH WOW");
        return updatedAd;
    }

}
