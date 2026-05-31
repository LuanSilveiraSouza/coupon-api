package com.luanss.couponapi.exception;

import java.util.UUID;

public class CouponAlreadyDeletedException extends RuntimeException {

    public CouponAlreadyDeletedException(UUID couponId) {
        super("Coupon with id " + couponId + " is already deleted.");
    }
}
