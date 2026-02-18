package service;

import dao.EventDAO;
import dao.EventDAOImpl;
import dto.Event;

import java.util.List;

public class EventService {

    private EventDAO dao = new EventDAOImpl();

    public void createEvent(Event event) {
        dao.createEvent(event);
    }

    public void deleteEvent(int id) {
        dao.deleteEvent(id);
    }

    public void viewEvents() {
        List<Event> list = dao.getAllEvents();
        for (Event e : list) {
            System.out.println(
                    e.getId() + " | " +
                    e.getEventName() + " | " +
                    e.getEventDate() + " | " +
                    e.getVenue() + " | Registered: " + e.getRegisteredCount()
            );
        }
    }

    public void register(int eventId, String name) {
        dao.registerParticipant(eventId, name);
    }

    public void markAttendance(int regId) {
        dao.markAttendance(regId);
    }
}
