package de.brightslearning.backend.picture;

import org.springframework.data.repository.CrudRepository;

public interface PictureDAO extends CrudRepository<Picture, Integer> {
}
