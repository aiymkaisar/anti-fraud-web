package com.example.practice3.repository;

import com.example.practice3.model.FraudTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FraudTestRepository extends JpaRepository<FraudTest, Long> {

    @Query("SELECT f FROM FraudTest f ORDER BY f.id DESC")
    List<FraudTest> findAllTestsOrdered();
}

