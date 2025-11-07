package com.bank.common_repository.repository;

import com.bank.common_domain.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    Optional<TransactionEntity> findByTransactionId(String transactionId);

    @Query("SELECT CAST(SUBSTRING(t.transactionId, 5) AS long) FROM TransactionEntity t ORDER BY t.transactionId DESC LIMIT 1")
    Long findMaxTransactionNumericPart();

    // Original methods
    List<TransactionEntity> findByFromAccountId(String fromAccountId);
    
    List<TransactionEntity> findByFromAccountIdAndInitiatedTimestampBetween(
            String fromAccountId, LocalDateTime start, LocalDateTime end);

    // NEW: Search by either unpadded or padded account ID
    @Query("SELECT t FROM TransactionEntity t WHERE " +
           "(t.fromAccountId = :unpaddedId OR t.fromAccountId = :paddedId) " +
           "ORDER BY t.initiatedTimestamp DESC")
    List<TransactionEntity> findByFromAccountIdFlexible(
            @Param("unpaddedId") String unpaddedId,
            @Param("paddedId") String paddedId);

    @Query("SELECT t FROM TransactionEntity t WHERE " +
           "(t.fromAccountId = :unpaddedId OR t.fromAccountId = :paddedId) " +
           "AND t.initiatedTimestamp BETWEEN :start AND :end " +
           "ORDER BY t.initiatedTimestamp DESC")
    List<TransactionEntity> findByFromAccountIdFlexibleAndTimestampBetween(
            @Param("unpaddedId") String unpaddedId,
            @Param("paddedId") String paddedId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
}
