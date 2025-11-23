package com.stemlink.tutor;

import com.stemlink.tutor.util.*;
import java.time.LocalDateTime;

public class Exercise2 {
    public static void main(String[] args) {
        System.out.println("=== Testing BookingValidator ===");
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        System.out.println("Future time valid? " + BookingValidator.isValidBookingTime(futureTime));
        System.out.println("3 hours valid? " + BookingValidator.isValidDuration(3));
        System.out.println("5 hours valid? " + BookingValidator.isValidDuration(5));

        System.out.println("\n=== Testing FeeCalculator ===");
        System.out.println("Standard 2h: LKR " + FeeCalculator.calculateTotal("STANDARD", 2));
        System.out.println("Urgent 3h: LKR " + FeeCalculator.calculateTotal("URGENT", 3));

        System.out.println("\n=== Testing DateTimeFormatter ===");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Standard: " + DateTimeFormatter.formatDateTime(now));
        System.out.println("Long: " + DateTimeFormatter.formatDateLong(now));
        System.out.println("Time: " + DateTimeFormatter.formatTime(now));
    }
}
