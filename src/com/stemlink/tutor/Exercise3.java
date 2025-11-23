package com.stemlink.tutor;

import com.stemlink.tutor.model.Booking;
import java.time.LocalDateTime;

public class Exercise3 {
    public static void main(String[] args) {
        Booking booking1 = new Booking(
                "STU-001",
                "MEN-005",
                "Core Java OOP",
                LocalDateTime.of(2025, 11, 20, 14, 0),
                2
        );

        // booking1.bookingId = "BK-999";

        System.out.println("Original Booking:");
        System.out.println(booking1.getBookingDetails());

        Booking booking2 = new Booking(
                booking1.getStudentId(),
                booking1.getMentorId(),
                booking1.getSubject(),
                LocalDateTime.of(2025, 11, 21, 14, 0),
                3
        );

        System.out.println();
        System.out.println("'Modified' Booking (new object):");
        System.out.println(booking2.getBookingDetails());

        System.out.println();
        System.out.println("Are they the same object? " + (booking1 == booking2));
        System.out.println("Original booking unchanged? " + (booking1.getDurationHours() == 2));
    }
}
