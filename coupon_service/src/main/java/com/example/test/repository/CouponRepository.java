package com.example.test.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.test.model.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, Long> {

    Optional<Coupon> findByCouponCode(String couponCode);
}
