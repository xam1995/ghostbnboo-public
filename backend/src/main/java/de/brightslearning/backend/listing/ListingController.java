package de.brightslearning.backend.listing;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ListingController {

    @GetMapping("/api/listings")
    public List<Listing> showListing(){
        List<Listing> response = new ArrayList<>(List.of(
                new Listing(42, "Hauptstr.1", "Titel", "Irgendeine Beschreibung", "img-link", 56),
                new Listing(42, "Hauptstr.1", "Titel", "Irgendeine Beschreibung", "img-link", 56)
        ));
        return response;
    }

    @GetMapping("/api/listings/{id}")
    public Listing showListingFromId(@PathVariable Integer id){
        Listing listing = new Listing(42, "Hauptstr.1", "Titel", "Irgenadfsdgsdfgdf", "img-link", 56);
        return listing;
    }

    @PostMapping("/api/listings")
    public Listing createListing(@RequestBody Listing newListing){
        return newListing;
    }

    @DeleteMapping("/api/listings/{id}")
    public Listing deleteListing(@PathVariable Integer id){
        Listing listingDelete = new Listing(42, "Hauptstr.1", "Titel", "Ifdgddf", "img-link", 56);
        return listingDelete;
    }

    @PutMapping("/api/listing/{id}")
    public Listing updateListing(@PathVariable Integer id, @RequestBody Listing updatedListing){
        updatedListing.setDescription("UPDATED YA");
        return updatedListing;
    }
}


//
//    @PostMapping("/api/guestbook")
//    public EntryDTO write(@RequestBody EntryDTO entryDTO) {
//        Entry entry = entryRepository.save(new Entry(entryDTO.getName(), entryDTO.getText()));
//        return new EntryDTO(entry.getName(), entry.getText());  // ???
//    }