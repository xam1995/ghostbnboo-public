package de.brightslearning.backend.picture;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PictureDAO extends CrudRepository<Picture, Integer> {
    List<Picture> findAll();
}
