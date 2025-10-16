package org.amanda.ee_demo_5;

import org.amanda.ee_demo_5.dto.MessageCreationDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import reactor.core.publisher.Mono;

@Service
public class MessageService {

    private final MessageRepository repo;
    private final MessageMapper mapper;
    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @Autowired
    public MessageService(MessageRepository repo, MessageMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public Mono<Message> createMessage(MessageCreationDTO messageCreationDTO){
        log.info("New message was created and saved");
        return repo.save(mapper.toEntity(messageCreationDTO));
    }

}
