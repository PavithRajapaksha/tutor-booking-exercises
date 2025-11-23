package com.stemlink.tutor.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SessionRequest {
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final String sessionNotes;
    private final List<String> materialsNeeded;
    private final boolean isUrgent;
    private final LocalDateTime preferredTime;
    private final int maxStudents;

    private SessionRequest(Builder builder) {
        this.studentId = builder.studentId;
        this.mentorId = builder.mentorId;
        this.subject = builder.subject;
        this.sessionNotes = builder.sessionNotes;
        this.materialsNeeded = Collections.unmodifiableList(new ArrayList<>(builder.materialsNeeded));
        this.isUrgent = builder.isUrgent;
        this.preferredTime = builder.preferredTime;
        this.maxStudents = builder.maxStudents;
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

    public String getSessionNotes() {
        return sessionNotes;
    }

    public List<String> getMaterialsNeeded() {
        return materialsNeeded;
    }

    public boolean isUrgent() {
        return isUrgent;
    }

    public LocalDateTime getPreferredTime() {
        return preferredTime;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SessionRequest {").append(System.lineSeparator());
        sb.append("  Student: ").append(studentId).append(" | Mentor: ").append(mentorId).append(System.lineSeparator());
        sb.append("  Subject: ").append(subject).append(System.lineSeparator());
        if (maxStudents > 1) {
            sb.append("  Type: Group (max ").append(maxStudents).append(" students) | Urgent: ").append(isUrgent ? "Yes" : "No").append(System.lineSeparator());
        } else {
            sb.append("  Type: Individual | Urgent: ").append(isUrgent ? "Yes" : "No").append(System.lineSeparator());
        }
        sb.append("  Notes: ").append(sessionNotes == null || sessionNotes.isEmpty() ? "(none)" : sessionNotes).append(System.lineSeparator());
        sb.append("  Materials: ").append(materialsNeeded.isEmpty() ? "(none)" : materialsNeeded).append(System.lineSeparator());
        if (preferredTime == null) {
            sb.append("  Preferred Time: Not specified").append(System.lineSeparator());
        } else {
            sb.append("  Preferred Time: ").append(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm").format(preferredTime)).append(System.lineSeparator());
        }
        sb.append("}");
        return sb.toString();
    }

    public static class Builder {
        private final String studentId;
        private final String mentorId;
        private final String subject;

        private String sessionNotes = "";
        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;

        private boolean maxStudentsWasSet = false;

        public Builder(String studentId, String mentorId, String subject) {
            this.studentId = studentId;
            this.mentorId = mentorId;
            this.subject = subject;
        }

        public Builder sessionNotes(String notes) {
            this.sessionNotes = notes;
            return this;
        }

        public Builder materialsNeeded(List<String> materials) {
            if (materials == null) {
                this.materialsNeeded = new ArrayList<>();
            } else {
                this.materialsNeeded = new ArrayList<>(materials);
            }
            return this;
        }

        public Builder isUrgent(boolean urgent) {
            this.isUrgent = urgent;
            return this;
        }

        public Builder preferredTime(LocalDateTime time) {
            this.preferredTime = time;
            return this;
        }

        public Builder maxStudents(int max) {
            this.maxStudents = max;
            this.maxStudentsWasSet = true;
            return this;
        }

        public SessionRequest build() {
            if (subject == null || subject.trim().isEmpty()) {
                throw new IllegalArgumentException("Subject must not be empty");
            }
            if (maxStudentsWasSet && maxStudents < 2) {
                throw new IllegalArgumentException("Group sessions must allow at least 2 students");
            }
            if (isUrgent && preferredTime != null && preferredTime.isAfter(LocalDateTime.now().plusDays(7))) {
                throw new IllegalArgumentException("Urgent sessions cannot be scheduled more than 7 days in advance");
            }
            return new SessionRequest(this);
        }
    }
}
