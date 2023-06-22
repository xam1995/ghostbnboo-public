package de.brightslearning.backend.listing;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ListingService {

    ArrayList<Listing> listings = new ArrayList<>();

    //###
    @PostConstruct
    private void generateData(){
        this.listings.add(new Listing(55, "hjkasd", "tiuhaksd", "akhsf", "imglink", 43));
        this.listings.add(new Listing(56, "affs", "ggggggg", "xxxxxxxxxx", "imglink", 43));
        this.listings.add(new Listing(57, "gggadd", "sssssss", "yyyyyyy", "imglink", 43));
    }

    //###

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

