package com.luanss.couponapi.exception;

import java.time.LocalDate;

public class CouponExpirationInvalidException extends RuntimeException {

    public CouponExpirationInvalidException(LocalDate expirationDate) {
        super("Expiration date must not be before current date: " + expirationDate);
    }
}
