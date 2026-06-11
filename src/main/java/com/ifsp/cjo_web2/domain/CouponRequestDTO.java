package com.ifsp.cjo_web2.domain.coupon;

public record CouponRequestDTO(
        String code,
        Integer discount,
        Long valid
) {
}