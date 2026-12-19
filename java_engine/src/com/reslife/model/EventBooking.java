package com.reslife.model;

import java.util.Arrays;

public class EventBooking extends ResidentRequest {
    private String eventName;
    private int expectedAttendance;
    private String[] equipmentNeeded;

    public EventBooking(String requestId, String studentNumber, String venue,
                        String timestamp, String eventName, int expectedAttendance, String[] equipmentNeeded) {
        super(requestId, studentNumber, venue, timestamp);
        this.eventName = eventName;
        this.expectedAttendance = expectedAttendance;
        this.equipmentNeeded = equipmentNeeded;
    }

    public String getEventName() {
        return eventName;
    }

    public int getExpectedAttendance() {
        return expectedAttendance;
    }

    @Override
    public int calculateUrgencyScore() {
        if (expectedAttendance >= 60) return 55;
        if (expectedAttendance >= 30) return 40;
        return 20;
    }

    @Override
    public String getResolutionProtocol() {
        return "Confirm venue availability, reserve " + Arrays.toString(equipmentNeeded) + ", and notify security.";
    }

    @Override
    public String toString() {
        return super.toString() + " | EVENT: " + eventName + " (" + expectedAttendance + " guests)";
    }
}