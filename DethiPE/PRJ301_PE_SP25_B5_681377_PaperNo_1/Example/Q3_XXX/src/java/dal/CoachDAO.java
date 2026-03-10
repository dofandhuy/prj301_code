package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Coach;
import model.Position;

public class CoachDAO extends DBContext {
    
    public ArrayList<Coach> getAllCoaches() {
        ArrayList<Coach> coaches = new ArrayList<>();
        try {
            String sql = "SELECT c.*, p.PositionName FROM Coachs c "
                    + "JOIN Positions p ON c.PositionID = p.PositionID";
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Coach c = new Coach();
                c.setCoachID(rs.getString("CoachID"));
                c.setCoachName(rs.getString("CoachName"));
                c.setGender(rs.getBoolean("Gender"));
                c.setExperienceYear(rs.getInt("ExperienceYear"));
                
                Position p = new Position();
                p.setPositionID(rs.getInt("PositionID"));
                p.setPositionName(rs.getString("PositionName"));
                c.setPosition(p);
                
                coaches.add(c);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return coaches;
    }
    
    public Coach getCoachByID(String coachID) {
        try {
            String sql = "SELECT c.*, p.PositionName FROM Coachs c "
                    + "JOIN Positions p ON c.PositionID = p.PositionID "
                    + "WHERE c.CoachID = ?";
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, coachID);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                Coach c = new Coach();
                c.setCoachID(rs.getString("CoachID"));
                c.setCoachName(rs.getString("CoachName"));
                c.setGender(rs.getBoolean("Gender"));
                c.setExperienceYear(rs.getInt("ExperienceYear"));
                
                Position p = new Position();
                p.setPositionID(rs.getInt("PositionID"));
                p.setPositionName(rs.getString("PositionName"));
                c.setPosition(p);
                
                return c;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }
    
    public void updateCoach(Coach c) {
        try {
            String sql = "UPDATE Coachs SET CoachName=?, Gender=?, "
                    + "ExperienceYear=?, PositionID=? WHERE CoachID=?";
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, c.getCoachName());
            st.setBoolean(2, c.isGender());
            st.setInt(3, c.getExperienceYear());
            st.setInt(4, c.getPosition().getPositionID());
            st.setString(5, c.getCoachID());
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

}
