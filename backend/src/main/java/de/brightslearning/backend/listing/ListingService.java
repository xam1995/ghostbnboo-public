package de.brightslearning.backend.listing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ListingService {


    private ListingDAO listingDAO;

    @Autowired
    public ListingService(ListingDAO listingDAO) {
        this.listingDAO = listingDAO;
    }

    public List<Listing> findAll(){
        return this.listingDAO.findAll();
    }

    public Listing findyById(Integer id){
        return listingDAO.findById(id).orElse(null);
    }

    public Listing save(Listing listing){
        return listingDAO.save(listing);
    }

    public Listing delete(Integer id){
        this.listingDAO.deleteById(id);
        return this.listingDAO.findById(id).orElse(null);
    }
}

