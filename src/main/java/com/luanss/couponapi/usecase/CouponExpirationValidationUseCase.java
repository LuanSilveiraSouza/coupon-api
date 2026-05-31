package com.luanss.couponapi.usecase;

import com.luanss.couponapi.exception.CouponExpirationInvalidException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class CouponExpirationValidationUseCase {

    public void validate(LocalDate expirationDate) {
        if (expirationDate == null || expirationDate.isBefore(LocalDate.now())) {
            throw new CouponExpirationInvalidException(expirationDate);
        }
    }
}
