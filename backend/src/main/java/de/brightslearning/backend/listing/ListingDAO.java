package de.brightslearning.backend.listing;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ListingDAO extends CrudRepository<Listing, Integer> {
    List<Listing> findAll();
}
