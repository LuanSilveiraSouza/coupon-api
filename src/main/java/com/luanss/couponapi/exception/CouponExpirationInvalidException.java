package com.luanss.couponapi.exception;

import java.time.Instant;

public class CouponExpirationInvalidException extends RuntimeException {

    public CouponExpirationInvalidException(Instant expirationDate) {
        super("Expiration date must not be before current date: " + expirationDate);
    }
}
