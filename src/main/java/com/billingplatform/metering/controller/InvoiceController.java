package com.billingplatform.metering.controller;

import com.billingplatform.metering.dto.InvoiceDto;
import com.billingplatform.metering.service.MeteringService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private MeteringService meteringService;

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceDto> getInvoice(@PathVariable Long id) {
        InvoiceDto dto = meteringService.getInvoice(id);
        return ResponseEntity.ok(dto);
    }
}
