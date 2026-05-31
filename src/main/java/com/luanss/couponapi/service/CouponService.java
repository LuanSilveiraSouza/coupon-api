package com.luanss.couponapi.service;

import com.luanss.couponapi.dto.CouponRequest;
import com.luanss.couponapi.model.Coupon;
import com.luanss.couponapi.model.Status;
import com.luanss.couponapi.repository.CouponRepository;
import com.luanss.couponapi.usecase.CouponAlreadyDeletedUseCase;
import com.luanss.couponapi.usecase.CouponCodeNormalizationUseCase;
import com.luanss.couponapi.usecase.CouponDiscountNormalizationUseCase;
import com.luanss.couponapi.usecase.CouponExpirationValidationUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class CouponService {

    private final CouponRepository couponRepository;
    private final CouponAlreadyDeletedUseCase couponAlreadyDeletedUserCase;
    private final CouponCodeNormalizationUseCase couponCodeNormalizationUseCase;
    private final CouponDiscountNormalizationUseCase couponDiscountNormalizationUseCase;
    private final CouponExpirationValidationUseCase couponExpirationValidationUseCase;

    public CouponService(
            CouponRepository couponRepository,
            CouponAlreadyDeletedUseCase couponAlreadyDeletedUserCase,
            CouponCodeNormalizationUseCase couponCodeNormalizationUseCase,
            CouponDiscountNormalizationUseCase couponDiscountNormalizationUseCase,
            CouponExpirationValidationUseCase couponExpirationValidationUseCase) {
        this.couponRepository = couponRepository;
        this.couponAlreadyDeletedUserCase = couponAlreadyDeletedUserCase;
        this.couponCodeNormalizationUseCase = couponCodeNormalizationUseCase;
        this.couponDiscountNormalizationUseCase = couponDiscountNormalizationUseCase;
        this.couponExpirationValidationUseCase = couponExpirationValidationUseCase;
    }

    public Optional<Coupon> findById(UUID id) {
        return couponRepository.findById(id);
    }

    @Transactional
    public Coupon create(CouponRequest request) {
        couponExpirationValidationUseCase.validate(request.getExpirationDate());
        
        String normalizedCode = couponCodeNormalizationUseCase.normalize(request.getCode());
        var discountValue = couponDiscountNormalizationUseCase.normalize(request.getDiscountValue());

        Coupon coupon = new Coupon(
            normalizedCode,
            request.getDescription(),
            discountValue,
            request.getExpirationDate()
        );
        coupon.setPublished(Boolean.TRUE.equals(request.getPublished()));
        coupon.setStatus(Status.ACTIVE);
        return couponRepository.save(coupon);
    }

    @Transactional
    public boolean delete(UUID id) {
        return couponRepository.findById(id)
                .map(coupon -> {
                    couponAlreadyDeletedUserCase.validate(coupon);
                    coupon.setStatus(Status.DELETED);
                    couponRepository.save(coupon);
                    return true;
                })
                .orElse(false);
    }
}
