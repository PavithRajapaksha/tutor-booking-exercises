package com.stemlink.tutor.util;

import java.time.LocalDateTime;

public class DateTimeFormatter {
    private DateTimeFormatter() {}

    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) return "";
        return java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").format(dateTime);
    }

    public static String formatDateLong(LocalDateTime dateTime) {
        if (dateTime == null) return "";
        return java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy").format(dateTime);
    }

    public static String formatTime(LocalDateTime dateTime) {
        if (dateTime == null) return "";
        return java.time.format.DateTimeFormatter.ofPattern("h:mm a").format(dateTime);
    }
}
