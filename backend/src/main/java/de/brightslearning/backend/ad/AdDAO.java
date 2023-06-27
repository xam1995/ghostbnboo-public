package de.brightslearning.backend.ad;

import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface AdDAO extends CrudRepository<Ad, Integer> {
    List<Ad> findAll();
}


