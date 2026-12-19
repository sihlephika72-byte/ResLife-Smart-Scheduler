package com.reslife.model;

public abstract class ResidentRequest implements Prioritizable, Comparable<ResidentRequest> {
    private String requestId;
    private String studentNumber;
    private String roomOrVenue;
    private String timestamp;

    public ResidentRequest(String requestId, String studentNumber, String roomOrVenue, String timestamp) {
        this.requestId = requestId;
        this.studentNumber = studentNumber;
        this.roomOrVenue = roomOrVenue;
        this.timestamp = timestamp;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public String getRoomOrVenue() {
        return roomOrVenue;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String getUrgencyLabel() {
        int score = calculateUrgencyScore();
        if (score >= 90) return "CRITICAL";
        if (score >= 60) return "HIGH";
        if (score >= 30) return "NORMAL";
        return "LOW";
    }

    @Override
    public int compareTo(ResidentRequest other) {
        int scoreComparison = Integer.compare(other.calculateUrgencyScore(), this.calculateUrgencyScore());
        if (scoreComparison != 0) {
            return scoreComparison;
        }
        return this.timestamp.compareTo(other.timestamp);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ResidentRequest)) return false;
        ResidentRequest other = (ResidentRequest) obj;
        return this.requestId.equals(other.requestId);
    }

    public abstract String getResolutionProtocol();

    @Override
    public String toString() {
        return String.format("[%s | %s (%d)] %s | Room/Venue: %s | Student: %s",
                requestId, getUrgencyLabel(), calculateUrgencyScore(), timestamp, roomOrVenue, studentNumber);
    }
}