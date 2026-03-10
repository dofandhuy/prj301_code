package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Position;

public class PositionDAO extends DBContext {
    
    public ArrayList<Position> getCoachPositions() {
        ArrayList<Position> positions = new ArrayList<>();
        try {
            String sql = "SELECT * FROM Positions WHERE Type = 2";
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Position p = new Position();
                p.setPositionID(rs.getInt("PositionID"));
                p.setPositionName(rs.getString("PositionName"));
                p.setType(rs.getInt("Type"));
                positions.add(p);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return positions;
    }

}
