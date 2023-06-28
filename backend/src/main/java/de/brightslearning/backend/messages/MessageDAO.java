package de.brightslearning.backend.messages;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface MessageDAO extends CrudRepository<Message, Integer> {

    List<Message> findAll();

    Optional<Message> findById(Integer id);

    List<Message> findByReceiverIdOrSenderId (Integer receiverId, Integer senderId);

    Message save(Message message);

    void deleteById(Integer id);

    void deleteAllByReceiverIdOrSenderId(Integer receiverId, Integer senderId);

    List<Message> findByListingId(Integer listingId);

}
