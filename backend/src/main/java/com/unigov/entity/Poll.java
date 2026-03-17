package com.unigov.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Document(collection = "polls")
public class Poll {
    @Id
    private String id;

    @NotBlank
    private String question;

    private List<PollOptionEmbed> options = new ArrayList<>();

    private LocalDateTime deadline;

    private boolean active = true;

    private String creatorId;

    private String creatorName;

    private LocalDateTime createdAt;

    public Poll() {
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
    public List<PollOptionEmbed> getOptions() { return options; }
    public void setOptions(List<PollOptionEmbed> options) { this.options = options; }
    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public String getCreatorId() { return creatorId; }
    public void setCreatorId(String creatorId) { this.creatorId = creatorId; }
    public String getCreatorName() { return creatorName; }
    public void setCreatorName(String creatorName) { this.creatorName = creatorName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public int getTotalVotes() {
        return options.stream().mapToInt(o -> o.getVoterIds() != null ? o.getVoterIds().size() : 0).sum();
    }

    public boolean hasUserVoted(String userId) {
        return options.stream().anyMatch(o -> o.getVoterIds() != null && o.getVoterIds().contains(userId));
    }

    public int getUserVotedOptionIndex(String userId) {
        for (int i = 0; i < options.size(); i++) {
            if (options.get(i).getVoterIds() != null && options.get(i).getVoterIds().contains(userId)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Embedded poll option — stored inside the Poll document, not a separate collection.
     */
    public static class PollOptionEmbed {
        private String text;
        private Set<String> voterIds = new HashSet<>();

        public PollOptionEmbed() {}

        public PollOptionEmbed(String text) {
            this.text = text;
        }

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public Set<String> getVoterIds() { return voterIds; }
        public void setVoterIds(Set<String> voterIds) { this.voterIds = voterIds; }
    }
}
