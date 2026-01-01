package com.example.clubconnect;

public class EventModel {

    private String eventId;
    private String title;
    private String date;
    private String sportType;
    private String location;

    public EventModel() {}

    public EventModel(String eventId ,String title, String date, String sportType, String location) {
        this.eventId = eventId;
        this.title = title;
        this.date = date;
        this.sportType = sportType;
        this.location = location;

    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    public String getTitle() { return title; }

    public void setTitle(String title) {this.title = title;}
    public String getDate() { return date; }

    public void setDate(String date) {this.date = date; }
    public String getSportType(){return sportType; }

    public void setSportType(String sport) {this.sportType = sport; }

    public String getLocation(){return location; }

    public void setLocation(String location) {this.location = location; }
}
