package com.billingplatform.metering.service.impl;

import com.billingplatform.metering.dto.InvoiceDto;
import com.billingplatform.metering.dto.SubscriptionResponseDto;
import com.billingplatform.metering.dto.UsageInDto;
import com.billingplatform.metering.entity.Invoice;
import com.billingplatform.metering.entity.UsageEvent;
import com.billingplatform.metering.repository.InvoiceRepository;
import com.billingplatform.metering.repository.UsageEventRepository;
import com.billingplatform.metering.service.CoreClient;
import com.billingplatform.metering.service.MeteringService;
import com.billingplatform.metering.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.*;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MeteringServiceImpl implements MeteringService {

    private CoreClient coreClient;
    private UsageEventRepository usageEventRepo;
    private InvoiceRepository invoiceRepo;
    private RatingService ratingService;

    @Value("${meter.tax-rate:0.18}")
    private BigDecimal taxRate;

    @Override
    @Transactional
    public InvoiceDto processUsage(UsageInDto usage) {
        // 1. validate subscription via Core
        SubscriptionResponseDto subscription = coreClient.getSubscription(usage.getSubscriptionId());
        if (subscription == null) {
            throw new IllegalArgumentException("Subscription not found in core");
        }

        // 2. persist usage event
        UsageEvent ev = UsageEvent.builder()
                .subscriptionId(usage.getSubscriptionId())
                .eventType(usage.getEventType())
                .units(usage.getUnits())
                .rawPayload(null)
                .build();
        usageEventRepo.save(ev);

        // 3. find billing cycle start (UTC month)
        LocalDate now = LocalDate.now(ZoneOffset.UTC);
        LocalDate cycleStart = LocalDate.of(now.getYear(), now.getMonth(), 1);
        LocalDate cycleEnd = cycleStart.withDayOfMonth(cycleStart.lengthOfMonth());

        // 4. load or create invoice
        Invoice invoice = invoiceRepo.findBySubscriptionIdAndCycleStart(usage.getSubscriptionId(), cycleStart)
                .orElseGet(() -> {
                    Invoice i = Invoice.builder()
                            .subscriptionId(usage.getSubscriptionId())
                            .cycleStart(cycleStart)
                            .cycleEnd(cycleEnd)
                            .subtotal(BigDecimal.ZERO)
                            .taxAmount(BigDecimal.ZERO)
                            .total(BigDecimal.ZERO)
                            .status("DRAFT")
                            .build();
                    return i;
                });

        // 5. compute amount for this event (POC: per-event rating)
        BigDecimal amount = ratingService.rate(subscription, usage.getUnits());

        // 6. update invoice totals
        invoice.setSubtotal(invoice.getSubtotal().add(amount));
        BigDecimal tax = invoice.getSubtotal().multiply(taxRate);
        invoice.setTaxAmount(tax);
        invoice.setTotal(invoice.getSubtotal().add(tax));
        invoice.setUpdatedAt(Instant.now());
        Invoice saved = invoiceRepo.save(invoice);

        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceDto getInvoice(Long invoiceId) {
        Invoice inv = invoiceRepo.findById(invoiceId)
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found"));
        return toDto(inv);
    }

    private InvoiceDto toDto(Invoice inv) {
        return new InvoiceDto(
                inv.getId(),
                inv.getSubscriptionId(),
                inv.getCycleStart(),
                inv.getCycleEnd(),
                inv.getSubtotal(),
                inv.getTaxAmount(),
                inv.getTotal(),
                inv.getStatus(),
                inv.getUpdatedAt()
        );
    }
}
