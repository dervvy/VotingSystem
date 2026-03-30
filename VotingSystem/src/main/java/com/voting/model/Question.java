package com.voting.model;

import java.time.LocalDate;

public class Question {
    private Long id;
    private Long voteId;    // внешний ключ
    private String content;
    private LocalDate dateVote;

    public Question() {}

    public Question(Long id, Long voteId, String content, LocalDate dateVote) {
        this.id = id;
        this.voteId = voteId;
        this.content = content;
        this.dateVote = dateVote;
    }

    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getVoteId() { return voteId; }
    public void setVoteId(Long voteId) { this.voteId = voteId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDate getDateVote() { return dateVote; }
    public void setDateVote(LocalDate dateVote) { this.dateVote = dateVote; }
}