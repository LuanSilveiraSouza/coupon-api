package com.luanss.couponapi.usecase;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CouponCodeNormalizationUseCaseTest {

    private final CouponCodeNormalizationUseCase useCase = new CouponCodeNormalizationUseCase();

    @Test
    void normalizeShouldRemoveNonAlphanumericCharacters() {
        String normalized = useCase.normalize("AB!C#123$%");

        assertEquals("ABC123", normalized);
    }

    @Test
    void normalizeShouldTrimToSixCharacters() {
        String normalized = useCase.normalize("ABCDEF123");

        assertEquals("ABCDEF", normalized);
    }
}
