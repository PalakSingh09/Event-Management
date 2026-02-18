package dao;
import dto.Event;
import util.DBConnection;
import java.sql.*;                
import java.util.List;            
import java.util.ArrayList; 


public class EventDAOImpl implements EventDAO {

    @Override
    public void createEvent(Event event) {
        String sql = "INSERT INTO events (event_name, event_date, venue) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, event.getEventName());
            ps.setDate(2, event.getEventDate());
            ps.setString(3, event.getVenue());
            ps.executeUpdate();
            System.out.println("Event created successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteEvent(int id) {
        String sql = "DELETE FROM events WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Event deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Event> getAllEvents() {
        List<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Event(
                        rs.getInt("id"),
                        rs.getString("event_name"),
                        rs.getDate("event_date"),
                        rs.getString("venue"),
                        rs.getInt("registered_count")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void registerParticipant(int eventId, String name) {
        String insertSql = "INSERT INTO registrations (event_id, participant_name) VALUES (?, ?)";
        String updateSql = "UPDATE events SET registered_count = registered_count + 1 WHERE id=?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps1 = con.prepareStatement(insertSql);
            ps1.setInt(1, eventId);
            ps1.setString(2, name);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(updateSql);
            ps2.setInt(1, eventId);
            ps2.executeUpdate();

            System.out.println("Participant registered successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void markAttendance(int registrationId) {
        String sql = "UPDATE registrations SET attended = TRUE WHERE reg_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, registrationId);
            ps.executeUpdate();
            System.out.println("Attendance marked!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
