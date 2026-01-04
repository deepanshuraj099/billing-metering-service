package com.billingplatform.metering.service.impl;

import com.billingplatform.metering.dto.SubscriptionResponseDto;
import com.billingplatform.metering.exception.ExternalServiceException;
import com.billingplatform.metering.service.CoreClient;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;

@Service
@RequiredArgsConstructor
public class CoreClientImpl implements CoreClient {

    private  RestTemplate restTemplate;

    @Value("${meter.core-base-url}")
    private String coreBaseUrl;

    @Override
    public SubscriptionResponseDto getSubscription(Long subscriptionId) {
        try {
            String url = coreBaseUrl + "/api/v1/subscriptions/" + subscriptionId;
            ResponseEntity<SubscriptionResponseDto> resp =
                    restTemplate.getForEntity(url, SubscriptionResponseDto.class);
            return resp.getBody();
        } catch (RestClientException ex) {
            throw new ExternalServiceException("Failed to call core service: " + ex.getMessage(), ex);
        }
    }
}
