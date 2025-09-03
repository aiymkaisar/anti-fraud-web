package com.example.practice3.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class CheckRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String checkedValue;

    private LocalDateTime checkedAt;

    // геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getCheckedValue() { return checkedValue; }
    public void setCheckedValue(String checkedValue) { this.checkedValue = checkedValue; }

    public LocalDateTime getCheckedAt() { return checkedAt; }
    public void setCheckedAt(LocalDateTime checkedAt) { this.checkedAt = checkedAt; }
}
