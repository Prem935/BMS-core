package com.bms.bms_core.strategies.pricing;

import com.bms.bms_core.enums.SeatType;

public class WeekendPricingStrategy implements PricingStrategy{
    @Override
    public double calculatePrice(double basePrice, SeatType seatType) {
        return switch (seatType){
            case RECLINER -> basePrice * 2.0;
            case REGULAR -> basePrice * 2.5;
            case PREMIUM -> basePrice * 3.0;
            case VIP -> basePrice * 4.0;
        };
    }
}
