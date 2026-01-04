package com.billingplatform.metering.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Instant;

@Data
@AllArgsConstructor
public class InvoiceDto {
    private Long id;
    private Long subscriptionId;
    private LocalDate cycleStart;
    private LocalDate cycleEnd;
    private BigDecimal subtotal;
    private BigDecimal taxAmount;
    private BigDecimal total;
    private String status;
    private Instant updatedAt;
}
