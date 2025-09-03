package com.example.practice3.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "user_test_results")
public class UserTestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "test_id")
    private FraudTest test;

    private boolean userAnswer;
    private boolean isCorrect;
    private LocalDateTime attemptTime;

    // Конструкторы
    public UserTestResult() {
        this.attemptTime = LocalDateTime.now();
    }

    public UserTestResult(User user, FraudTest test, boolean userAnswer, boolean isCorrect) {
        this.user = user;
        this.test = test;
        this.userAnswer = userAnswer;
        this.isCorrect = isCorrect;
        this.attemptTime = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public FraudTest getTest() {
        return test;
    }

    public void setTest(FraudTest test) {
        this.test = test;
    }

    public boolean isUserAnswer() {
        return userAnswer;
    }

    public void setUserAnswer(boolean userAnswer) {
        this.userAnswer = userAnswer;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }

    public LocalDateTime getAttemptTime() {
        return attemptTime;
    }

    public void setAttemptTime(LocalDateTime attemptTime) {
        this.attemptTime = attemptTime;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserTestResult result = (UserTestResult) o;
        return userAnswer == result.userAnswer &&
                isCorrect == result.isCorrect &&
                Objects.equals(id, result.id) &&
                Objects.equals(user, result.user) &&
                Objects.equals(test, result.test) &&
                Objects.equals(attemptTime, result.attemptTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, user, test, userAnswer, isCorrect, attemptTime);
    }

    @Override
    public String toString() {
        return "UserTestResult{" +
                "id=" + id +
                ", user=" + user.getId() +
                ", test=" + test.getId() +
                ", userAnswer=" + userAnswer +
                ", isCorrect=" + isCorrect +
                ", attemptTime=" + attemptTime +
                '}';
    }
}