package com.example.clubconnect;

public class Events {

    private String id;
    private String title;
    private String sportType;
    private String date;
    private String location;
    public Events() {}

    public Events(String title, String sportType, String date, String location) {
        this.title = title;
        this.sportType = sportType;
        this.date = date;
        this.location = location;
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public String getSportType() { return sportType; }
    public String getDate() { return date; }
    public String getLocation() { return location; }
}
