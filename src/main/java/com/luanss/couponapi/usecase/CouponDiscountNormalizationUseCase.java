package com.luanss.couponapi.usecase;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CouponDiscountNormalizationUseCase {

    private static final BigDecimal MINIMUM_DISCOUNT = BigDecimal.valueOf(0.5);

    public BigDecimal normalize(BigDecimal discountValue) {
        if (discountValue == null) {
            return MINIMUM_DISCOUNT;
        }
        return discountValue.compareTo(MINIMUM_DISCOUNT) < 0 ? MINIMUM_DISCOUNT : discountValue;
    }
}
