package com.luanss.couponapi.controller;

import com.luanss.couponapi.dto.CouponRequest;
import com.luanss.couponapi.exception.CouponAlreadyDeletedException;
import com.luanss.couponapi.exception.CouponExpirationInvalidException;
import com.luanss.couponapi.model.Coupon;
import com.luanss.couponapi.service.CouponService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/coupon")
public class CouponController {

    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coupon> getById(@PathVariable UUID id) {
        return couponService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Coupon> createCoupon(@Valid @RequestBody CouponRequest request) {
        Coupon saved = couponService.create(request);
        return ResponseEntity.created(URI.create("/coupons/" + saved.getId())).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        if (!couponService.delete(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(CouponAlreadyDeletedException.class)
    public ResponseEntity<String> handleAlreadyDeleted(CouponAlreadyDeletedException exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    @ExceptionHandler(CouponExpirationInvalidException.class)
    public ResponseEntity<String> handleInvalidExpiration(CouponExpirationInvalidException exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }
}
