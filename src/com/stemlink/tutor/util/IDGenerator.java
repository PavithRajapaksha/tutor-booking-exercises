package com.stemlink.tutor.util;

public final class IDGenerator {
    private static int studentCounter = 1;
    private static int mentorCounter = 1;
    private static int bookingCounter = 1;

    private IDGenerator() {}

    public static synchronized String generateStudentId() {
        String id = String.format("STU-%03d", studentCounter);
        studentCounter++;
        return id;
    }

    public static synchronized String generateMentorId() {
        String id = String.format("MEN-%03d", mentorCounter);
        mentorCounter++;
        return id;
    }

    public static synchronized String generateBookingId() {
        String id = String.format("BK-%03d", bookingCounter);
        bookingCounter++;
        return id;
    }
}
