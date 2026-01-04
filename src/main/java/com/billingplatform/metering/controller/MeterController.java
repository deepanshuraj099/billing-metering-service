package com.billingplatform.metering.controller;

import com.billingplatform.metering.dto.InvoiceDto;
import com.billingplatform.metering.dto.UsageInDto;
import com.billingplatform.metering.service.MeteringService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MeterController {

    private MeteringService meteringService;

    @PostMapping("/meter/usage")
    public ResponseEntity<InvoiceDto> ingestUsage(@RequestBody @Valid UsageInDto dto,
                                                  @RequestHeader(value = "X-API-KEY", required = false) String apiKey) {
        // For POC we accept requests; later add API key validation
        InvoiceDto invoice = meteringService.processUsage(dto);
        return ResponseEntity.ok(invoice);
    }
}
