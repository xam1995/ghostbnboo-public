package de.brightslearning.backend.messages;

import org.springframework.data.repository.CrudRepository;

public interface MessageDAO extends CrudRepository<Message, Integer>{
}
