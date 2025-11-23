package com.stemlink.tutor.util;

import java.time.LocalDateTime;

public class BookingValidator {
    private BookingValidator() {}

    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime != null && bookingTime.isAfter(LocalDateTime.now());
    }

    public static boolean isValidDuration(int hours) {
        return hours >= 1 && hours <= 4;
    }

    public static boolean isSlotAvailable(
            LocalDateTime newStart,
            LocalDateTime newEnd,
            LocalDateTime existingStart,
            LocalDateTime existingEnd
    ) {
        if (newStart == null || newEnd == null || existingStart == null || existingEnd == null) {
            return false;
        }
        boolean overlap = newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart);
        return !overlap;
    }
}
