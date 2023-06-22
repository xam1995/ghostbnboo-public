package de.brightslearning.backend.messages;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Service
public class MessageService {
    Timestamp timestamp = Timestamp.valueOf("2022-01-01 00:00:00");
    private List<Message> fakeMessage = new ArrayList<>();

    @PostConstruct
    private void setup() {
        fakeMessage = new ArrayList<>(List.of(
        new Message(1, 2, 3, 4, "HuBuhhh!", timestamp),
        new Message(11, 12, 13, 14, "HuBuhhh, HuiBuhh!", timestamp)));

    }

    public List<Message> findAll() {
        return fakeMessage;
    }

    public Message findById(Integer id) {
        return fakeMessage.get(id - 1);
    }

    public List<Message> findByUserId(Integer user_id) {
        return fakeMessage;
    }

    public Message save(Message newMessage) {
        newMessage.setId(fakeMessage.size()); //Service kümmert sich um id nicht doppelt
        fakeMessage.add(newMessage); //kümmert sich speichern
        return newMessage; //um Antworten
    }

    public Message delete(Integer id) {
        Message deletedMessage = new Message();
        for (int i = 0; i < fakeMessage.size(); i++) {
            if (fakeMessage.get(id).getId().equals(id)) {
                deletedMessage = fakeMessage.get(i);
            }
        }
        return deletedMessage;
    }

    public List<Message> deleteAll(Integer user_id) {
        return fakeMessage;
    }
}
