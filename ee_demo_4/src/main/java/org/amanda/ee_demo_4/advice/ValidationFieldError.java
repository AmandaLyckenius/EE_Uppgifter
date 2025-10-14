package org.amanda.ee_demo_4.advice;

public record ValidationFieldError(
        String field,
        String message
) {
}
