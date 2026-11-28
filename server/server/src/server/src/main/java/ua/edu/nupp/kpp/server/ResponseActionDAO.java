package ua.edu.nupp.kpp.server;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResponseActionDAO {
    public void add(ResponseAction action) throws SQLException {
        String sql = "INSERT INTO response_action(incident_id, description, planned_date) VALUES(?, ?, ?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, action.getIncidentId());
            p.setString(2, action.getDescription());
            p.setString(3, action.getPlannedDate());
            p.executeUpdate();
        }
    }

    public List<ResponseAction> getByIncidentId(long incidentId) throws SQLException {
        List<ResponseAction> list = new ArrayList<>();
        String sql = "SELECT id, incident_id, description, planned_date FROM response_action WHERE incident_id=? ORDER BY id";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, incidentId);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    list.add(new ResponseAction(r.getLong("id"), r.getLong("incident_id"), r.getString("description"), r.getString("planned_date")));
                }
            }
        }
        return list;
    }

    public void delete(long id) throws SQLException {
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement("DELETE FROM response_action WHERE id=?")) {
            p.setLong(1, id);
            p.executeUpdate();
        }
    }
}
