package de.brightslearning.backend.ad;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class AdController {

    private AdService adService;

    @Autowired
    public AdController(AdService adService) {
        this.adService = adService;
    }

    @GetMapping("/api/ads/{id}")
    public Ad showAd(@PathVariable Integer id){
        return adService.findyById(id);
    }

    @GetMapping("/api/ads/l/{listingId}")
    public List<Ad> showAdList(@PathVariable Integer listingId){
        return adService.findAll();
    }

    @PostMapping("/api/ads")
    public Ad createAd(@RequestBody Ad ad){
        return adService.save(ad);
    }

    @DeleteMapping("/api/ads/{id}")
    public Ad deleteAd(@PathVariable Integer id){
        return adService.delete(id);
    }

    @PutMapping("/api/ads/{id}")
    public Ad updateAd(@PathVariable Integer id, @RequestBody Ad updatedAd){
        updatedAd.setDescription("UPDATED! MUCH WOW");
        return adService.save(updatedAd);
    }

}
