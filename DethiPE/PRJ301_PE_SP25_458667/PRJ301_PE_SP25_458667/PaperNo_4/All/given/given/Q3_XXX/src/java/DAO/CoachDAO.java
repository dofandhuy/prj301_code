package dao;

import dal.DBContext;
import entity.Coach;
import entity.Position;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoachDAO extends DBContext {
    
    public List<Position> getPositionsByType(int type) throws SQLException {
        List<Position> positions = new ArrayList<>();
        String sql = "SELECT PositionID, PositionName FROM Positions WHERE Type = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, type);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Position position = new Position();
                    position.setPositionID(rs.getString("PositionID"));
                    position.setPositionName(rs.getString("PositionName"));
                    positions.add(position);
                }
            }
        }
        return positions;
    }
    
    public List<Coach> getAllCoaches() throws SQLException {
        List<Coach> coaches = new ArrayList<>();
        String sql = "SELECT c.CoachID, c.CoachName, c.ExperienceYear, p.PositionName " +
                     "FROM Coachs c JOIN Positions p ON c.PositionID = p.PositionID";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Coach coach = new Coach();
                coach.setCoachID(rs.getString("CoachID"));
                coach.setCoachName(rs.getString("CoachName"));
                coach.setExperienceYear(rs.getInt("ExperienceYear"));
                coach.setPositionName(rs.getString("PositionName"));
                coaches.add(coach);
            }
        }
        return coaches;
    }
    
    public List<Coach> getCoachesByPosition(String positionId) throws SQLException {
        List<Coach> coaches = new ArrayList<>();
        String sql = "SELECT c.CoachID, c.CoachName, c.ExperienceYear, p.PositionName " +
                     "FROM Coachs c JOIN Positions p ON c.PositionID = p.PositionID " +
                     "WHERE p.PositionID = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, positionId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Coach coach = new Coach();
                    coach.setCoachID(rs.getString("CoachID"));
                    coach.setCoachName(rs.getString("CoachName"));
                    coach.setExperienceYear(rs.getInt("ExperienceYear"));
                    coach.setPositionName(rs.getString("PositionName"));
                    coaches.add(coach);
                }
            }
        }
        return coaches;
    }
    
    public List<Coach> getCoachesSorted() throws SQLException {
        List<Coach> coaches = new ArrayList<>();
        String sql = "SELECT c.CoachID, c.CoachName, c.ExperienceYear, p.PositionName " +
                     "FROM Coachs c JOIN Positions p ON c.PositionID = p.PositionID " +
                     "ORDER BY c.ExperienceYear ASC";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Coach coach = new Coach();
                coach.setCoachID(rs.getString("CoachID"));
                coach.setCoachName(rs.getString("CoachName"));
                coach.setExperienceYear(rs.getInt("ExperienceYear"));
                coach.setPositionName(rs.getString("PositionName"));
                coaches.add(coach);
            }
        }
        return coaches;
    }
}