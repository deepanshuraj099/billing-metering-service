package com.billingplatform.metering.service;

import com.billingplatform.metering.dto.InvoiceDto;
import com.billingplatform.metering.dto.UsageInDto;

public interface MeteringService {
    InvoiceDto processUsage(UsageInDto usage);
    InvoiceDto getInvoice(Long invoiceId);
}
