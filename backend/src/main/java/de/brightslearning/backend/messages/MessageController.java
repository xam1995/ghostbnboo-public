package de.brightslearning.backend.messages;

import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@RestController
public class MessageController {

    List<Message> messageList = new ArrayList<>();

    Timestamp timestamp = Timestamp.valueOf("2022-01-01 00:00:00");

    @PostConstruct
    public List<Message> messagesList() {

        messageList.add(new Message(1, 2, 3, 4, "HuBuhhh!", timestamp));
        messageList.add(new Message(11, 12, 13, 14, "HuBuhhh, HuiBuhh!", timestamp));
        return messageList;

    }

    @GetMapping("/api/messages")
    public List<Message> getMessagesList() {
        return messageList;
    }

    @GetMapping("/api/messages/{id}")
    public Message getMessage(@PathVariable Integer id) {
        Message singleMessage = new Message(123, 1232, 1233, 1234, "HuBuhhh!", timestamp);
        return singleMessage;
    }

    @GetMapping("/api/messages/{user_id}")
    public List<Message> getMessageFromOneUser(@PathVariable Integer user_id) {
        return messageList;
    }

    @PostMapping("/api/messages")
    public Message createMessage(@RequestBody Message newMessage) {
        messageList.add(newMessage);
        return newMessage;
    }

    @PutMapping("/api/messages/{id}")
    public Message updateMessages(@PathVariable Integer id, @RequestBody Message updatedMessages) {
        for (int i = 0; i < messageList.size(); i++) {
            Message message = messageList.get(i);
            if (message.getId().equals(id)) {
                message.setMessageText(updatedMessages.getMessageText());
                return message;
            }
        }
        return null;
    }

    @DeleteMapping("/api/messages/{id}")
    public Message deleteMessage(@PathVariable Integer id) {
        Message messageDeleted = new Message(100, 200, 300, 400, "Deleted!", timestamp);
        return messageDeleted;
    }

    @DeleteMapping("/api/messages/{user_id}")
    public List<Message> deleteMessagesFromUser(@PathVariable Integer user_id) {
        return messageList;
    }
}
