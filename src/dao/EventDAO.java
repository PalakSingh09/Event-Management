package dao;

import dto.Event;
import java.util.List;

public interface EventDAO {

    void createEvent(Event event);
    void deleteEvent(int id);
    List<Event> getAllEvents();
    void registerParticipant(int eventId, String name);
    void markAttendance(int registrationId);
}
