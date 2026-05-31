package com.luanss.couponapi.usecase;

import com.luanss.couponapi.exception.CouponExpirationInvalidException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CouponExpirationValidationUseCaseTest {

    private final CouponExpirationValidationUseCase useCase = new CouponExpirationValidationUseCase();

    @Test
    void validateShouldNotThrowForTodayExpiration() {
        assertDoesNotThrow(() -> useCase.validate(LocalDate.now()));
    }

    @Test
    void validateShouldNotThrowForFutureExpiration() {
        assertDoesNotThrow(() -> useCase.validate(LocalDate.now().plusDays(1)));
    }

    @Test
    void validateShouldThrowForPastExpiration() {
        assertThrows(CouponExpirationInvalidException.class, () -> useCase.validate(LocalDate.now().minusDays(1)));
    }

    @Test
    void validateShouldThrowForNullExpiration() {
        assertThrows(CouponExpirationInvalidException.class, () -> useCase.validate(null));
    }
}
