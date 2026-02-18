package dto;

import java.sql.Date;

public class Event {

    private int id;
    private String eventName;
    private Date eventDate;
    private String venue;
    private int registeredCount;

    public Event() {}

    public Event(String eventName, Date eventDate, String venue) {
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.venue = venue;
    }

    public Event(int id, String eventName, Date eventDate, String venue, int registeredCount) {
        this.id = id;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.venue = venue;
        this.registeredCount = registeredCount;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public Date getEventDate() { return eventDate; }
    public void setEventDate(Date eventDate) { this.eventDate = eventDate; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public int getRegisteredCount() { return registeredCount; }
    public void setRegisteredCount(int registeredCount) { this.registeredCount = registeredCount; }
}
