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

    @GetMapping("/api/messages/u/{userId}")
    public List<Message> getMessageFromOneUser(@PathVariable Integer userId) {
        return messageService.findByUserId(userId);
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
        return messageService.deleteById(id);
    }

    @DeleteMapping("/api/messages/u/{userId}")
    public List<Message> deleteMessagesFromUser(@PathVariable Integer userId) {
        return messageService.deleteAll(userId);
    }

    @GetMapping("/api/messages/l/{listingId}")
    public List<Message> findByListingId(@PathVariable Integer listingId){
        return messageService.findByListingId(listingId);
    }
}
