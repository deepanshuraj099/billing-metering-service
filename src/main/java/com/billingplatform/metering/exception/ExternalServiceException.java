package com.billingplatform.metering.exception;

public class ExternalServiceException extends RuntimeException {
    public ExternalServiceException(String msg) { super(msg); }
    public ExternalServiceException(String msg, Throwable t) { super(msg, t); }
}
