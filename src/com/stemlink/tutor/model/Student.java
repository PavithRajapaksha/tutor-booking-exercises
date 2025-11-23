package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IDGenerator;

public final class Student {
    private final String studentId;
    private final String name;
    private final String email;
    private static int totalStudents = 0;

    public Student(String name, String email) {
        this.studentId = IDGenerator.generateStudentId();
        this.name = name;
        this.email = email;
        totalStudents++;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDetails() {
        return String.format("%s, %s, %s", studentId, name, email);
    }

    public static int getTotalStudents() {
        return totalStudents;
    }

    @Override
    public String toString() {
        return String.format("%s - %s", studentId, name);
    }
}
