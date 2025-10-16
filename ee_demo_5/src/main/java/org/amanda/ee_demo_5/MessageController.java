package org.amanda.ee_demo_5;

import jakarta.validation.Valid;
import org.amanda.ee_demo_5.dto.MessageCreationDTO;
import org.amanda.ee_demo_5.dto.MessageResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/message")
public class MessageController {

    private final MessageService messageService;
    private final MessageMapper mapper;

    public MessageController(MessageService messageService, MessageMapper mapper) {
        this.messageService = messageService;
        this.mapper = mapper;
    }
    @PostMapping("/create")
    public Mono<ResponseEntity<MessageResponseDTO>> createMessage(@Valid @RequestBody MessageCreationDTO messageCreationDTO){
        return messageService.createMessage(messageCreationDTO)
                .map(savedMessage -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(mapper.toResponseDTO(savedMessage))
                );
    }
}
