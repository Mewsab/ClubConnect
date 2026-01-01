package com.example.clubconnect;

public class CourtBookingModel {

    private String userId;
    private String sportType;
    private String courtNumber;
    private String date;
    private String timeSlot;

    public CourtBookingModel() {}

    public String getSportType() { return sportType; }
    public String getCourtNumber() { return courtNumber; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }
}

