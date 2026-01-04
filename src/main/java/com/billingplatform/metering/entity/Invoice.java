package com.billingplatform.metering.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "meter_invoice",
        uniqueConstraints = @UniqueConstraint(columnNames = {"subscription_id", "cycle_start"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "subscription_id", nullable = false)
    private Long subscriptionId;

    @Column(name = "cycle_start", nullable = false)
    private LocalDate cycleStart;

    @Column(name = "cycle_end", nullable = false)
    private LocalDate cycleEnd;

    @Column(precision = 18, scale = 6)
    private BigDecimal subtotal = BigDecimal.ZERO;

    @Column(precision = 18, scale = 6)
    private BigDecimal taxAmount = BigDecimal.ZERO;

    @Column(precision = 18, scale = 6)
    private BigDecimal total = BigDecimal.ZERO;

    private String status = "DRAFT";

    private Instant updatedAt = Instant.now();
}
