package com.stemlink.tutor.util;

public class FeeCalculator {
    private static final double STANDARD_RATE = 1500.0;
    private static final double URGENT_RATE = 2500.0;
    private static final double GROUP_RATE = 1200.0;
    private static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    private FeeCalculator() {}

    public static double calculateBaseFee(String bookingType, int hours) {
        if (bookingType == null) {
            return 0.0;
        }
        switch (bookingType.toUpperCase()) {
            case "URGENT":
                return URGENT_RATE * hours;
            case "GROUP":
                return GROUP_RATE * hours;
            default:
                return STANDARD_RATE * hours;
        }
    }

    public static double calculatePlatformFee(double baseFee) {
        return baseFee * PLATFORM_FEE_PERCENTAGE;
    }

    public static double calculateTotal(String bookingType, int hours) {
        double base = calculateBaseFee(bookingType, hours);
        double platform = calculatePlatformFee(base);
        return base + platform;
    }
}
