package de.brightslearning.backend.ad;

import de.brightslearning.backend.listing.Listing;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedList;
import java.util.List;

@RestController
public class AdController {
    @GetMapping("/api/ads/:id")
    public Ad showAd(){
        Ad ad = new Ad(4, "Titöl", "Beschreibung", "img-link", 51);
        return ad;
    }

    @GetMapping("/api/ads/:listingId")
    public List<Ad> showAdList(){
        //Listing listing = new Listing(42, "Hauptstr.1", "Titel", "Irgendeine Beschreibung", "img-link", 56);
        List<Ad> responseAd = new LinkedList<>();
        return responseAd;
    }

    @PostMapping("/api/ads")
    public Ad createAd(@RequestBody Ad ad){
        //Listing listingUno = new Listing(42, "Hauptstr.1", "Titel", "Irgendeine Beschreibung", "img-link", 56);
        return ad;
    }

    @DeleteMapping("/api/ads/:id")
    public Listing deleteListing(){
        return null;
    }

    @PutMapping("/api/ads/:id")
    public Listing updateListing(){
        return null;
    }
}
