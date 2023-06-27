package de.brightslearning.backend.messages;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {

    private MessageDAO messageDAO;

    @Autowired
    public MessageService(MessageDAO messageDAO) {
        this.messageDAO = messageDAO;
    }


    public List<Message> findAll() {
        return messageDAO.findAll();
    }

    public Message findById(Integer id) {

        return messageDAO.findById(id).orElse(null);
    }

    public List<Message> findByUserId(Integer userId) {

        return messageDAO.findByReceiverIdOrSenderId(userId, userId);
    }

    public Message save(Message newMessage) {
        newMessage.setId(null);
        return messageDAO.save(newMessage);
    }

    public Message deleteById(Integer id) {
        Message deletedMessage = messageDAO.findById(id).orElse(null);
        if (deletedMessage != null) {
            messageDAO.deleteById(id);
        }
        return deletedMessage;
    }

    public List<Message> deleteAll(Integer userId) {
        List<Message> deletedMessages = messageDAO.findByReceiverIdOrSenderId(userId, userId);
        messageDAO.deleteAllByReceiverIdOrSenderId(userId, userId);
        return deletedMessages;
    }
}
