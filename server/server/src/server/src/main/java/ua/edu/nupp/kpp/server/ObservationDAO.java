package ua.edu.nupp.kpp.server;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ObservationDAO {
    public void add(Observation obs) throws SQLException {
        String sql = "INSERT INTO observation(incident_id, parameter_name, measured_value, unit) VALUES(?, ?, ?, ?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, obs.getIncidentId());
            p.setString(2, obs.getParameterName());
            p.setDouble(3, obs.getMeasuredValue());
            p.setString(4, obs.getUnit());
            p.executeUpdate();
        }
    }

    public List<Observation> getByIncidentId(long incidentId) throws SQLException {
        List<Observation> list = new ArrayList<>();
        String sql = "SELECT id, incident_id, parameter_name, measured_value, unit FROM observation WHERE incident_id=? ORDER BY id";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, incidentId);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    list.add(new Observation(r.getLong("id"), r.getLong("incident_id"), r.getString("parameter_name"), r.getDouble("measured_value"), r.getString("unit")));
                }
            }
        }
        return list;
    }

    public void delete(long id) throws SQLException {
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement("DELETE FROM observation WHERE id=?")) {
            p.setLong(1, id);
            p.executeUpdate();
        }
    }
}
