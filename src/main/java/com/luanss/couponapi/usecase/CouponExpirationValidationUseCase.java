package com.luanss.couponapi.usecase;

import com.luanss.couponapi.exception.CouponExpirationInvalidException;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class CouponExpirationValidationUseCase {

    public void validate(Instant expirationDate) {
        if (expirationDate == null || expirationDate.isBefore(Instant.now())) {
            throw new CouponExpirationInvalidException(expirationDate);
        }
    }
}
