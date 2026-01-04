package com.billingplatform.metering.repository;

import com.billingplatform.metering.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    Optional<Invoice> findBySubscriptionIdAndCycleStart(Long subscriptionId, LocalDate cycleStart);
}
