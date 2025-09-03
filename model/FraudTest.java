package com.example.practice3.model;

import jakarta.persistence.*;
@Entity
@Table(name = "fraud_test")
public class FraudTest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageUrl;
    private boolean isFraud;

    private String explanationRu;
    private String explanationKz;
    private String explanationEn;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isFraud() {
        return isFraud;
    }

    public void setFraud(boolean fraud) {
        isFraud = fraud;
    }

    public String getExplanationRu() {
        return explanationRu;
    }

    public void setExplanationRu(String explanationRu) {
        this.explanationRu = explanationRu;
    }

    public String getExplanationKz() {
        return explanationKz;
    }

    public void setExplanationKz(String explanationKz) {
        this.explanationKz = explanationKz;
    }

    public String getExplanationEn() {
        return explanationEn;
    }

    public void setExplanationEn(String explanationEn) {
        this.explanationEn = explanationEn;
    }

}

