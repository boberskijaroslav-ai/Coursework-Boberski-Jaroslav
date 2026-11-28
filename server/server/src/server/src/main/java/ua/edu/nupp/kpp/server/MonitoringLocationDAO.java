package ua.edu.nupp.kpp.server;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MonitoringLocationDAO {
    public void add(MonitoringLocation loc) throws SQLException {
        String sql = "INSERT INTO monitoring_location(code, name, region) VALUES(?, ?, ?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, loc.getCode());
            p.setString(2, loc.getName());
            p.setString(3, loc.getRegion());
            p.executeUpdate();
        }
    }

    public List<MonitoringLocation> getAll() throws SQLException {
        List<MonitoringLocation> list = new ArrayList<>();
        String sql = "SELECT id, code, name, region FROM monitoring_location ORDER BY id";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) {
                list.add(new MonitoringLocation(r.getLong("id"), r.getString("code"), r.getString("name"), r.getString("region")));
            }
        }
        return list;
    }

    public MonitoringLocation getById(long id) throws SQLException {
        String sql = "SELECT id, code, name, region FROM monitoring_location WHERE id=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setLong(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? new MonitoringLocation(r.getLong("id"), r.getString("code"), r.getString("name"), r.getString("region")) : null;
            }
        }
    }

    public void update(MonitoringLocation loc) throws SQLException {
        String sql = "UPDATE monitoring_location SET code=?, name=?, region=? WHERE id=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, loc.getCode());
            p.setString(2, loc.getName());
            p.setString(3, loc.getRegion());
            p.setLong(4, loc.getId());
            p.executeUpdate();
        }
    }

    public void delete(long id) throws SQLException {
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement("DELETE FROM monitoring_location WHERE id=?")) {
            p.setLong(1, id);
            p.executeUpdate();
        }
    }
}
