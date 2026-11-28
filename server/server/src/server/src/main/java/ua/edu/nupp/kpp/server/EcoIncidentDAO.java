package ua.edu.nupp.kpp.server;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EcoIncidentDAO {
    public void add(EcoIncident inc) throws SQLException {
        String sql = "INSERT INTO eco_incident(location_id, title, state, pollution_level, limit_value, area_score, population_score, f1, f2, f3, risk_index) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            bind(p, inc);
            p.executeUpdate();
        }
    }

    public List<EcoIncident> getAll() throws SQLException {
        List<EcoIncident> list = new ArrayList<>();
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement("SELECT * FROM eco_incident ORDER BY id"); ResultSet r = p.executeQuery()) {
            while (r.next()) list.add(map(r));
        }
        return list;
    }

    public EcoIncident getById(long id) throws SQLException {
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement("SELECT * FROM eco_incident WHERE id=?")) {
            p.setLong(1, id);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? map(r) : null;
            }
        }
    }

    public void update(EcoIncident inc) throws SQLException {
        String sql = "UPDATE eco_incident SET location_id=?, title=?, state=?, pollution_level=?, limit_value=?, area_score=?, population_score=?, f1=?, f2=?, f3=?, risk_index=? WHERE id=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            bind(p, inc);
            p.setLong(12, inc.getId());
            p.executeUpdate();
        }
    }

    public void updateState(long id, IncidentState state) throws SQLException {
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement("UPDATE eco_incident SET state=? WHERE id=?")) {
            p.setString(1, state.name());
            p.setLong(2, id);
            p.executeUpdate();
        }
    }

    public void delete(long id) throws SQLException {
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement("DELETE FROM eco_incident WHERE id=?")) {
            p.setLong(1, id);
            p.executeUpdate();
        }
    }

    private void bind(PreparedStatement p, EcoIncident inc) throws SQLException {
        p.setLong(1, inc.getLocationId());
        p.setString(2, inc.getTitle());
        p.setString(3, inc.getState().name());
        p.setDouble(4, inc.getPollutionLevel());
        p.setDouble(5, inc.getLimitValue());
        p.setDouble(6, inc.getAreaScore());
        p.setDouble(7, inc.getPopulationScore());
        p.setDouble(8, inc.getF1());
        p.setDouble(9, inc.getF2());
        p.setDouble(10, inc.getF3());
        p.setDouble(11, inc.getRiskIndex());
    }

    private EcoIncident map(ResultSet r) throws SQLException {
        return new EcoIncident(
                r.getLong("id"),
                r.getLong("location_id"),
                r.getString("title"),
                IncidentState.valueOf(r.getString("state")),
                r.getDouble("pollution_level"),
                r.getDouble("limit_value"),
                r.getDouble("area_score"),
                r.getDouble("population_score"),
                r.getDouble("f1"),
                r.getDouble("f2"),
                r.getDouble("f3"),
                r.getDouble("risk_index")
        );
    }
}
