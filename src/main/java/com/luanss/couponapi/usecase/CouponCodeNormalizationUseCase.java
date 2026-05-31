package com.luanss.couponapi.usecase;

import org.springframework.stereotype.Component;

@Component
public class CouponCodeNormalizationUseCase {

    public String normalize(String code) {
        String normalized = code.replaceAll("[^A-Za-z0-9]", "");
        return normalized.length() <= 6 ? normalized : normalized.substring(0, 6);
    }
}
