package com.bms.bms_core.strategies.pricing;

import com.bms.bms_core.enums.SeatType;

public class WeekDayPricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(double basePrice, SeatType seatType) {
        return switch (seatType){
            case RECLINER -> basePrice * 1.5;
            case REGULAR -> basePrice * 2.0;
            case PREMIUM -> basePrice * 2.5;
            case VIP -> basePrice * 3.0;
        };
    }
}
