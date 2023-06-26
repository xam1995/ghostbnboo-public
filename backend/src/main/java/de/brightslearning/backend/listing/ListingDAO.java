package de.brightslearning.backend.listing;

import org.springframework.data.repository.CrudRepository;

public interface ListingDAO extends CrudRepository<Listing, Integer> {
}
