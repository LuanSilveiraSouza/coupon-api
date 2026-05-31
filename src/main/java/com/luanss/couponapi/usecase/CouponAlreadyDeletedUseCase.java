package com.luanss.couponapi.usecase;

import com.luanss.couponapi.exception.CouponAlreadyDeletedException;
import com.luanss.couponapi.model.Coupon;
import com.luanss.couponapi.model.Status;
import org.springframework.stereotype.Component;

@Component
public class CouponAlreadyDeletedUseCase {

    public void validate(Coupon coupon) {
        if (coupon.getStatus() == Status.DELETED) {
            throw new CouponAlreadyDeletedException(coupon.getId());
        }
    }
}
