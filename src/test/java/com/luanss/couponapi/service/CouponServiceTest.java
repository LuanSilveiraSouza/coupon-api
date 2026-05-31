package com.luanss.couponapi.service;

import com.luanss.couponapi.dto.CouponRequest;
import com.luanss.couponapi.model.Coupon;
import com.luanss.couponapi.model.Status;
import com.luanss.couponapi.repository.CouponRepository;
import com.luanss.couponapi.usecase.CouponAlreadyDeletedUseCase;
import com.luanss.couponapi.usecase.CouponCodeNormalizationUseCase;
import com.luanss.couponapi.usecase.CouponDiscountNormalizationUseCase;
import com.luanss.couponapi.usecase.CouponExpirationValidationUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class CouponServiceTest {

    private CouponRepository couponRepository;
    private CouponService couponService;
    private CouponService couponServiceSpy;

    @Mock
    private CouponAlreadyDeletedUseCase couponAlreadyDeletedUseCase;

    @Mock
    private CouponCodeNormalizationUseCase couponCodeNormalizationUseCase;

    @Mock
    private CouponDiscountNormalizationUseCase couponDiscountNormalizationUseCase;

    @Mock
    private CouponExpirationValidationUseCase couponExpirationValidationUseCase;

    @BeforeEach
    void setUp() {
        couponRepository = mock(CouponRepository.class);
        couponService = new CouponService(
                couponRepository,
                couponAlreadyDeletedUseCase,
                couponCodeNormalizationUseCase,
                couponDiscountNormalizationUseCase,
                couponExpirationValidationUseCase);
        couponServiceSpy = spy(couponService);
    }

    @Test
    void createShouldCallRepositorySave() {
        CouponRequest request = new CouponRequest();
        request.setCode("A!B@C#1");
        request.setDescription("Test coupon");
        request.setDiscountValue(BigDecimal.valueOf(0.3));
        request.setExpirationDate(Instant.now().plusSeconds(3600));
        request.setPublished(true);

        when(couponCodeNormalizationUseCase.normalize(request.getCode())).thenReturn("ABC1");
        when(couponDiscountNormalizationUseCase.normalize(request.getDiscountValue()))
                .thenReturn(BigDecimal.valueOf(0.5));
        doNothing().when(couponExpirationValidationUseCase).validate(request.getExpirationDate());
        when(couponRepository.save(any(Coupon.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Coupon created = couponServiceSpy.create(request);

        assertEquals("ABC1", created.getCode());
        assertEquals(BigDecimal.valueOf(0.5), created.getDiscountValue());
        assertTrue(created.isPublished());
        assertEquals(Status.ACTIVE, created.getStatus());
        verify(couponRepository, times(1)).save(any(Coupon.class));
    }

    @Test
    void deleteShouldCallRepositorySaveWhenCouponExists() {
        UUID id = UUID.randomUUID();
        Coupon coupon = new Coupon(
                null,
                "CODE01",
                "Existing",
                BigDecimal.valueOf(0.5),
                Instant.now().plusSeconds(3600),
                false,
                false,
                Status.ACTIVE);

        when(couponRepository.findById(id)).thenReturn(Optional.of(coupon));
        doNothing().when(couponAlreadyDeletedUseCase).validate(coupon);
        when(couponRepository.save(any(Coupon.class))).thenAnswer(invocation -> invocation.getArgument(0));

        boolean deleted = couponServiceSpy.delete(id);

        assertTrue(deleted);
        verify(couponRepository, times(1)).save(eq(coupon));
        assertEquals(Status.DELETED, coupon.getStatus());
    }
}
