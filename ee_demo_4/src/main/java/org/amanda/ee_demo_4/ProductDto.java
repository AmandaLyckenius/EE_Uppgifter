package org.amanda.ee_demo_4;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductDto(

       Long id,

       @NotBlank(message = "Can not be empty")
               @Size(min = 2, max = 255, message = "Must be 2-255 chars")
       String name,

       @NotNull(message = "Can not be empty")
               @Positive(message = "Must be positive number")
       BigDecimal price
) {
}
