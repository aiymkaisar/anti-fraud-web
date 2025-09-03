package com.example.practice3.repository;

import com.example.practice3.model.UserTestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserTestResultRepository extends JpaRepository<UserTestResult, Long> {

    List<UserTestResult> findByUserId(Long userId);

    Optional<UserTestResult> findByUserIdAndTestId(Long userId, Long testId);

    @Query("SELECT COUNT(r) FROM UserTestResult r WHERE r.user.id = :userId")
    int countByUserId(@Param("userId") Long userId);

    @Query("SELECT COUNT(r) FROM UserTestResult r WHERE r.user.id = :userId AND r.isCorrect = true")
    int countCorrectByUserId(@Param("userId") Long userId);

    @Query(value = "SELECT " +
            "COUNT(*) as totalAttempts, " +
            "SUM(CASE WHEN is_correct = true THEN 1 ELSE 0 END) as correctAttempts " +
            "FROM user_test_results " +
            "WHERE user_id = :userId", nativeQuery = true)
    Object[] getUserStatistics(@Param("userId") Long userId);
}