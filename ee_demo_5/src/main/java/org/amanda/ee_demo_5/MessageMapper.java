package org.amanda.ee_demo_5;

import org.amanda.ee_demo_5.dto.MessageCreationDTO;
import org.amanda.ee_demo_5.dto.MessageResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MessageMapper {

    public Message toEntity(MessageCreationDTO messageCreationDTO){
        boolean pinned = (messageCreationDTO.pinned() != null) ? messageCreationDTO.pinned() : false;
        return new Message(
                null,
                messageCreationDTO.message(),
                LocalDateTime.now(),
                pinned
        );
    }

    public MessageResponseDTO toResponseDTO(Message message){
        return new MessageResponseDTO(
                message.getMessage()
        );
    }

}
