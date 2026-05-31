package com.luanss.couponapi.usecase;

import com.luanss.couponapi.exception.CouponAlreadyDeletedException;
import com.luanss.couponapi.model.Coupon;
import com.luanss.couponapi.model.Status;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CouponAlreadyDeletedUseCaseTest {

    private final CouponAlreadyDeletedUseCase useCase = new CouponAlreadyDeletedUseCase();

    @Test
    void validateShouldNotThrowForActiveCoupon() {
        Coupon coupon = new Coupon("CODE", "Description", BigDecimal.valueOf(0.5), LocalDate.now());
        coupon.setStatus(Status.ACTIVE);

        assertDoesNotThrow(() -> useCase.validate(coupon));
    }

    @Test
    void validateShouldThrowWhenCouponIsDeleted() {
        Coupon coupon = new Coupon("CODE", "Description", BigDecimal.valueOf(0.5), LocalDate.now());
        coupon.setStatus(Status.DELETED);

        assertThrows(CouponAlreadyDeletedException.class, () -> useCase.validate(coupon));
    }
}
