package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IDGenerator;
import java.time.LocalDateTime;

public final class Booking {
    private final String bookingId;
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final LocalDateTime scheduledTime;
    private final int durationHours;
    private final LocalDateTime createdAt;
    private final String status;

    public Booking(String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int durationHours) {
        this.bookingId = IDGenerator.generateBookingId();
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getMentorId() {
        return mentorId;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getStatus() {
        return status;
    }

    public String getBookingDetails() {
        java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        java.time.format.DateTimeFormatter createdDtf = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append("Booking ID: ").append(bookingId).append(System.lineSeparator());
        sb.append("Student: ").append(studentId).append(" | Mentor: ").append(mentorId).append(System.lineSeparator());
        sb.append("Subject: ").append(subject).append(System.lineSeparator());
        sb.append("Scheduled: ").append(dtf.format(scheduledTime)).append(System.lineSeparator());
        sb.append("Duration: ").append(durationHours).append(" hours").append(System.lineSeparator());
        sb.append("Status: ").append(status).append(System.lineSeparator());
        sb.append("Created: ").append(createdDtf.format(createdAt));
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Booking)) return false;
        Booking other = (Booking) o;
        return bookingId.equals(other.bookingId);
    }

    @Override
    public int hashCode() {
        return bookingId.hashCode();
    }
}
