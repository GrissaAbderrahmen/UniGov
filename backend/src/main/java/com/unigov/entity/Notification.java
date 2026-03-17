package com.unigov.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "notifications")
public class Notification {

    public enum NotificationType {
        NEW_ANNOUNCEMENT,
        COMPLAINT_STATUS_CHANGED,
        NEW_POLL,
        NEW_DECISION,
        NEW_MESSAGE,
        NEW_EVENT
    }

    @Id
    private String id;
    private String userId;
    private NotificationType type;
    private String message;
    private String referenceId;
    private boolean isRead;
    private Instant createdAt;

    public Notification() {
        this.createdAt = Instant.now();
        this.isRead = false;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public NotificationType getType() { return type; }
    public void setType(NotificationType type) { this.type = type; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getReferenceId() { return referenceId; }
    public void setReferenceId(String referenceId) { this.referenceId = referenceId; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
