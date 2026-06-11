package com.ifsp.cjo_web2.domain.service;

import com.ifsp.cjo_web2.domain.coupon.Coupon;
import com.ifsp.cjo_web2.domain.coupon.CouponRequestDTO;
import com.ifsp.cjo_web2.domain.event.Event;
import com.ifsp.cjo_web2.repositories.CouponRepository;
import com.ifsp.cjo_web2.repositories.EventRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class CouponService {

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private EventRepository eventRepository;

    public Coupon addCouponToEvent(UUID eventId, CouponRequestDTO couponData) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));

        Coupon coupon = new Coupon();

        coupon.setCode(couponData.code());
        coupon.setDiscount(couponData.discount());
        coupon.setValid(new Date(couponData.valid()));

        coupon.setEvent(event);

        return couponRepository.save(coupon);
    }

    public List<Coupon> findAll() {
        return couponRepository.findAll();
    }

    public Coupon findById(UUID id) {
        return couponRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cupom não encontrado"));
    }

    public void delete(UUID id) {
        Coupon coupon = findById(id);
        couponRepository.delete(coupon);
    }
}