package com.luanss.couponapi.usecase;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CouponDiscountNormalizationUseCaseTest {

    private final CouponDiscountNormalizationUseCase useCase = new CouponDiscountNormalizationUseCase();

    @Test
    void normalizeShouldReturnMinimumWhenValueIsBelowMinimum() {
        BigDecimal normalized = useCase.normalize(BigDecimal.valueOf(0.3));

        assertEquals(BigDecimal.valueOf(0.5), normalized);
    }

    @Test
    void normalizeShouldReturnSameValueWhenAtMinimum() {
        BigDecimal normalized = useCase.normalize(BigDecimal.valueOf(0.5));

        assertEquals(BigDecimal.valueOf(0.5), normalized);
    }

    @Test
    void normalizeShouldReturnSameValueWhenAboveMinimum() {
        BigDecimal normalized = useCase.normalize(BigDecimal.valueOf(1.0));

        assertEquals(BigDecimal.valueOf(1.0), normalized);
    }

    @Test
    void normalizeShouldReturnMinimumWhenValueIsNull() {
        BigDecimal normalized = useCase.normalize(null);

        assertEquals(BigDecimal.valueOf(0.5), normalized);
    }
}
