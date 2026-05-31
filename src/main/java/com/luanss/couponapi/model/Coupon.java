package com.luanss.couponapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "coupons")
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Coupon {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(length = 6, nullable = false)
    @NonNull
    private String code;

    @Column(length = 4096, nullable = false)
    @NonNull
    private String description;

    @Column(precision = 3, scale = 1, nullable = false)
    @NonNull
    private BigDecimal discountValue;

    @Column(nullable = false)
    @NonNull
    private Instant expirationDate;

    private boolean published = false;

    private boolean redeemed = false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    public Coupon() {}
}
