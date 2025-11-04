package com.bank.common_repository.repository;

import com.bank.common_domain.entity.CustomerOtp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerOtpRepository extends JpaRepository<CustomerOtp, Long> {

    Optional<CustomerOtp> findByCustomerId(String customerId);

    void deleteByCustomerId(String customerId);
}
