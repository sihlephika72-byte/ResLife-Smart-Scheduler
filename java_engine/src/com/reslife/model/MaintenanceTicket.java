package com.reslife.model;

public class MaintenanceTicket extends ResidentRequest {
    private String issueCategory;
    private boolean isSafetyHazard;
    private String description;

    public MaintenanceTicket(String requestId, String studentNumber, String roomOrVenue,
                             String timestamp, String issueCategory, boolean isSafetyHazard, String description) {
        super(requestId, studentNumber, roomOrVenue, timestamp);
        this.issueCategory = issueCategory;
        this.isSafetyHazard = isSafetyHazard;
        this.description = description;
    }

    public String getIssueCategory() {
        return issueCategory;
    }

    public boolean isSafetyHazard() {
        return isSafetyHazard;
    }

    @Override
    public int calculateUrgencyScore() {
        int score = 40;
        if (isSafetyHazard) score += 50;
        if (issueCategory.equals("ELECTRICAL") || issueCategory.equals("LOCK")) {
            score += 10;
        } else if (issueCategory.equals("PLUMBING")) {
            score += 5;
        }
        return score;
    }

    @Override
    public String getResolutionProtocol() {
        return isSafetyHazard
                ? "Dispatch on-call maintenance immediately and notify Residence Manager."
                : "Log in standard weekly maintenance roster.";
    }

    @Override
    public String toString() {
        return super.toString() + " | TICKET (" + issueCategory + "): " + description;
    }
}