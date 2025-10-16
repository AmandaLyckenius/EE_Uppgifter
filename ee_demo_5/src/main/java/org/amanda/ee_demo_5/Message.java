package org.amanda.ee_demo_5;

import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("messages")
public class Message {

    private Long id;
    private String message;

    @Column("created_at")
    private LocalDateTime createdAt;

    private boolean pinned;

    public Message(Long id, String message, LocalDateTime createdAt, boolean pinned) {
        this.id = id;
        this.message = message;
        this.createdAt = createdAt;
        this.pinned = pinned;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }
}
