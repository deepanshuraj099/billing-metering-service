package com.billingplatform.metering.service;

import com.billingplatform.metering.dto.SubscriptionResponseDto;

public interface CoreClient {
    SubscriptionResponseDto getSubscription(Long subscriptionId);
}
