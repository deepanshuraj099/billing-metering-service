package com.billingplatform.metering.repository;

import com.billingplatform.metering.entity.UsageEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsageEventRepository extends JpaRepository<UsageEvent, Long> {

    List<UsageEvent> findBySubscriptionIdAndReceivedAtBetween(Long subscriptionId, java.time.Instant start, java.time.Instant end);
}
