package de.brightslearning.backend.listing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ListingController {

    private ListingService listingService;

    @Autowired
    public ListingController(ListingService listingService) {
        this.listingService = listingService;
    }

    @GetMapping("/api/listings")
    public List<Listing> showListing(){
        return listingService.findAll();
    }

    @GetMapping("/api/listings/{id}")
    public Listing showListingFromId(@PathVariable Integer id){
        return listingService.findyById(id);
    }

    @PostMapping("/api/listings")
    public Listing createListing(@RequestBody Listing newListing){
        return listingService.save(newListing);
    }

    @DeleteMapping("/api/listings/{id}")
    public Listing deleteListing(@PathVariable Integer id){
        return listingService.delete(id);
    }

    @PutMapping("/api/listings/{id}")
    public Listing updateListing(@PathVariable Integer id, @RequestBody Listing updatedListing){
        updatedListing.setDescription("UPDATED YA");
        return listingService.save(updatedListing);
    }
}


