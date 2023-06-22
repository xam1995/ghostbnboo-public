package de.brightslearning.backend.messages;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MessageController {

    private MessageService messageService;

    @Autowired
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }


    @GetMapping("/api/messages")
    public List<Message> getMessagesList() {
        return messageService.findAll();
    }


    @GetMapping("/api/messages/{id}")
    public Message getMessage(@PathVariable Integer id) {
        return messageService.findById(id);
    }

    @GetMapping("/api/messages/u/{user_id}")
    public List<Message> getMessageFromOneUser(@PathVariable Integer user_id) {
        return messageService.findByUserId(user_id);
    }

    @PostMapping("/api/messages")
    public Message createMessage(@RequestBody Message newMessage) {
        return messageService.save(newMessage);
    }

    @PutMapping("/api/messages/{id}")
    public Message updateMessages(@PathVariable Integer id, @RequestBody Message updatedMessage) {
        return messageService.save(updatedMessage);
    }

    @DeleteMapping("/api/messages/{id}")
    public Message deleteMessage(@PathVariable Integer id) {
        return messageService.delete(id);
    }

    @DeleteMapping("/api/messages/u/{user_id}")
    public List<Message> deleteMessagesFromUser(@PathVariable Integer user_id) {
        return messageService.deleteAll(user_id);
    }
}
