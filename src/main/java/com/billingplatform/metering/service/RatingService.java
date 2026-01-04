package com.billingplatform.metering.service;

import com.billingplatform.metering.dto.SubscriptionResponseDto;

import java.math.BigDecimal;

public interface RatingService {
    BigDecimal rate(SubscriptionResponseDto subscription, long units);
}
