package com.billingplatform.metering.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "meter_usage_event")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
public class UsageEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long subscriptionId;

    private String eventType;

    private Long units;

    private Instant receivedAt = Instant.now();

    @Lob
    @Column(columnDefinition = "text")
    private String rawPayload;
}
