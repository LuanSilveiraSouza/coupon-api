package com.luanss.couponapi.usecase;

import com.luanss.couponapi.exception.CouponExpirationInvalidException;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CouponExpirationValidationUseCaseTest {

    private final CouponExpirationValidationUseCase useCase = new CouponExpirationValidationUseCase();

    @Test
    void validateShouldNotThrowForTodayExpiration() {
        assertDoesNotThrow(() -> useCase.validate(Instant.now().plusMillis(1)));
    }

    @Test
    void validateShouldNotThrowForFutureExpiration() {
        assertDoesNotThrow(() -> useCase.validate(Instant.now().plusSeconds(60)));
    }

    @Test
    void validateShouldThrowForPastExpiration() {
        assertThrows(CouponExpirationInvalidException.class, () -> useCase.validate(Instant.now().minusSeconds(60)));
    }

    @Test
    void validateShouldThrowForNullExpiration() {
        assertThrows(CouponExpirationInvalidException.class, () -> useCase.validate(null));
    }
}
