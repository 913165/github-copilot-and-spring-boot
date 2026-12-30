package com.cityshop;

import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderMailRepository extends JpaRepository<OrderMail, Long> {

    List<OrderMail> findTop20ByStatusAndNextTryBeforeOrderByNextTryAsc(
            MailStatus status, Instant now);
}
