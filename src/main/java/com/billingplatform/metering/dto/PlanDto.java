package com.billingplatform.metering.dto;

import com.billingplatform.metering.entity.PlanType;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class PlanDto {
    private String planKey;
    private PlanType type;
    private BigDecimal pricePerUnit;
    private BigDecimal flatFee;
    private Long freeUnits;
}
