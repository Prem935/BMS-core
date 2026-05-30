package com.bms.bms_core.strategies.pricing;

import com.bms.bms_core.enums.SeatType;

public interface PricingStrategy {

    public double calculatePrice(double basePrice, SeatType seatType);
}
