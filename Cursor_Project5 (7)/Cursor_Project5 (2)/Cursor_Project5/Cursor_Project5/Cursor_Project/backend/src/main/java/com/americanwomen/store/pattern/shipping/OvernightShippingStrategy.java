package com.americanwomen.store.pattern.shipping;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Overnight shipping strategy
 * Rule: Always $50.00 (no free shipping)
 */
@Component
public class OvernightShippingStrategy implements ShippingStrategy {
    private static final BigDecimal OVERNIGHT_SHIPPING_FEE = new BigDecimal("50.00");
    
    @Override
    public BigDecimal calculateShippingFee(BigDecimal subtotal) {
        // Overnight shipping is always $50, regardless of subtotal
        return OVERNIGHT_SHIPPING_FEE;
    }
    
    @Override
    public String getShippingMethodName() {
        return "OVERNIGHT";
    }
}

