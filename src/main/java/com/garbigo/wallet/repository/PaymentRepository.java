// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.garbigo.wallet.repository;

import com.garbigo.wallet.entity.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends MongoRepository<Payment, String> {
    List<Payment> findByUserIdOrderByCreatedAtDesc(String userId);

    Optional<Payment> findByReference(String reference);

    /** Used by IdempotencyService to detect a duplicate payment request before the wallet is touched. */
    boolean existsByReference(String reference);
}