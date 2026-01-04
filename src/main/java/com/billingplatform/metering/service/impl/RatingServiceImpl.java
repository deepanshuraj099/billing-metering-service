package com.billingplatform.metering.service.impl;

import com.billingplatform.metering.dto.SubscriptionResponseDto;
import com.billingplatform.metering.dto.PlanDto;
import com.billingplatform.metering.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

import static com.billingplatform.metering.entity.PlanType.*;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    @Override
    public java.math.BigDecimal rate(SubscriptionResponseDto subscription, long units) {
        if (subscription == null || subscription.getPlan() == null) {
            return BigDecimal.ZERO;
        }
        PlanDto p = subscription.getPlan();
        if (p.getType() == null) return BigDecimal.ZERO;

        switch (p.getType()) {
            case FLAT:
                return p.getFlatFee() == null ? BigDecimal.ZERO : p.getFlatFee();
            case USAGE:
                long freeUnits = p.getFreeUnits() == null ? 0L : p.getFreeUnits();
                long billable = Math.max(0L, units - freeUnits);
                BigDecimal price = p.getPricePerUnit() == null ? BigDecimal.ZERO : p.getPricePerUnit();
                return price.multiply(BigDecimal.valueOf(billable));
            case TIERED:
                // POC: not implemented — return zero or handle if you have tiers JSON
                return BigDecimal.ZERO;
            default:
                return BigDecimal.ZERO;
        }
    }
}
