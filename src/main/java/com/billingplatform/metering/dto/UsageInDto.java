package com.billingplatform.metering.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class UsageInDto {
    @NotNull
    private Long subscriptionId;

    @NotBlank
    private String eventType;

    @NotNull
    private Long units;
}
