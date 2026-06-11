package com.ifsp.cjo_web2.controller;

import com.ifsp.cjo_web2.domain.coupon.Coupon;
import com.ifsp.cjo_web2.domain.coupon.CouponRequestDTO;
import com.ifsp.cjo_web2.domain.service.CouponService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/coupon")
public class CouponController {

    @Autowired
    private CouponService couponService;

    // CREATE
    @PostMapping("/event/{eventId}")
    public ResponseEntity<Coupon> createCoupon(
            @PathVariable UUID eventId,
            @RequestBody CouponRequestDTO couponRequestDTO) {

        Coupon coupon = couponService.addCouponToEvent(eventId, couponRequestDTO);

        return ResponseEntity.ok(coupon);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Coupon>> findAll() {

        List<Coupon> coupons = couponService.findAll();

        return ResponseEntity.ok(coupons);
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Coupon> findById(
            @PathVariable UUID id) {

        Coupon coupon = couponService.findById(id);

        return ResponseEntity.ok(coupon);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID id) {

        couponService.delete(id);

        return ResponseEntity.noContent().build();
    }
}