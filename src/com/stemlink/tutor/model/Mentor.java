package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IDGenerator;

public final class Mentor {
    private final String mentorId;
    private final String name;
    private final String specialization;
    private final double hourlyRate;
    private final double rating;

    public Mentor(String name, String specialization, double hourlyRate) {
        this(name, specialization, hourlyRate, 5.0);
    }

    public Mentor(String name, String specialization, double hourlyRate, double rating) {
        this.mentorId = IDGenerator.generateMentorId();
        this.name = name;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.rating = rating;
    }

    public String getMentorId() {
        return mentorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s, LKR %.0f/hr, \u2B50%.1f)", mentorId, name, specialization, hourlyRate, rating);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Mentor)) return false;
        Mentor other = (Mentor) o;
        return mentorId.equals(other.mentorId);
    }

    @Override
    public int hashCode() {
        return mentorId.hashCode();
    }
}
