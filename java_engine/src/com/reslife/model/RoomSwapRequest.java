package com.reslife.model;

public class RoomSwapRequest extends ResidentRequest {
    private String targetRoom;
    private boolean isMedical;
    private String reason;

    public RoomSwapRequest(String requestId, String studentNumber, String currentRoom,
                           String timestamp, String targetRoom, boolean isMedical, String reason) {
        super(requestId, studentNumber, currentRoom, timestamp);
        this.targetRoom = targetRoom;
        this.isMedical = isMedical;
        this.reason = reason;
    }

    public String getTargetRoom() {
        return targetRoom;
    }

    public boolean isMedical() {
        return isMedical;
    }

    @Override
    public int calculateUrgencyScore() {
        return isMedical ? 80 : 25;
    }

    @Override
    public String getResolutionProtocol() {
        return isMedical
                ? "Verify medical certificate with ResLife Office and fast-track room reassignment."
                : "Queue for end-of-month house committee room allocation review.";
    }

    @Override
    public String toString() {
        return super.toString() + " | SWAP -> " + targetRoom + (isMedical ? " [MEDICAL]" : "") + ": " + reason;
    }
}