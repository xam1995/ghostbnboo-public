package de.brightslearning.backend.listing;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ListingService {

    ArrayList<Listing> listings = new ArrayList<>();

    @PostConstruct
    private void generateData(){
        this.listings.add(new Listing(1, "1313 Specter Street, Phantomville, Sleepy Hollow", "Ghostly Manor Escape", "akhsf", "https://media.istockphoto.com/id/155382004/photo/old-castle.jpg?s=612x612&w=0&k=20&c=bPwnSxbhHhF1q_OwfZAe_75rSDTlObvUA5pZpb3guuE=", 1, 90));
        this.listings.add(new Listing(2, "666 Cauldron Lane, Hexwood Village, Salem", "Witch's Cottage Getaway", "xxxxxxxxxx", "https://as1.ftcdn.net/v2/jpg/05/31/52/44/1000_F_531524449_4T5wtiDrdIYDlud9Hk0YRoRVquWiq3h5.jpg", 1, 125));
        this.listings.add(new Listing(3, "Jack-O-Lantern Lane, Harvestville, Halloweentown", "Pumpkin Patch Hideaway", "yyyyyyy", "https://i.ytimg.com/vi/AGukR-5uoOw/maxresdefault.jpg", 1, 70));
        this.listings.add(new Listing(4, "13 Eerie Lane, Shadowville, Transylvania", "Haunted Haven Retreat", "zzzzzz", "https://media.istockphoto.com/id/1171833307/de/foto/zombie-rising-out-of-a-graveyard-friedhof-in-spooky-dark-night.jpg?s=612x612&w=0&k=20&c=_mgw3a3mUJRJALxcmkcFZWBluD4r4zXrs2dPb41salk=", 1, 40));
    }

    public List<Listing> findAll(){
        return this.listings;
    }

    public Listing findyById(Integer id){
        for(Listing list: this.listings){
            if(list.getId().equals(id)){
                return list;
            }
        }
        return null;
    }

    public Listing save(Listing listing){
        this.listings.add(listing);
        return listing;
    }

    public Listing delete(Integer id){

        for(Listing list: listings){
            if(list.getId().equals(id)){
                this.listings.remove(list);
                return list;
            }
        }
        return null;
    }
}

