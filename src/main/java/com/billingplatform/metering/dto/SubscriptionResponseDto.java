package com.billingplatform.metering.dto;
 // If you use separate repos, copy PlanDto here instead
import lombok.Data;

import java.time.LocalDate;

@Data
public class SubscriptionResponseDto {
    private Long subscriptionId;
    private String status;
    private LocalDate startDate;
    private PlanDto plan;
    private Object customer; // simple; not used heavily in rating
}
