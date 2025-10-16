package org.amanda.ee_demo_5.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record MessageCreationDTO(

        @NotBlank(message = "Please enter a message")
                @Size(max = 255, message = "Message can be maximum 255 chars")
        String message,

        LocalDateTime createdAt,

        Boolean pinned
) {
}
