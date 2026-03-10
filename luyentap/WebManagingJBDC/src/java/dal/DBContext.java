package dal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Human;
import model.HumanType;

/**
 *
 * @author Admin
 */
public class DBContext {

    public Connection connection;

    public DBContext() {
        try {
            String user = "sa";
            String pass = "123";
            String url = "jdbc:sqlserver://DESKTOP-RRGO6M9:1433;databaseName=Human";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    public ArrayList<HumanType> getTypes() {
        ArrayList<HumanType> types = new ArrayList<>();
        try {
            String sql = "select HumanType.typeid,HumanType.typename from HumanType";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                HumanType ht = new HumanType();
                ht.setTypeiD(rs.getInt("typeid"));
                ht.setName(rs.getString("typename"));
                types.add(ht);
            }
            rs.close();
        } catch (SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
        return types;
    }

    public ArrayList<Human> getHumans() {
        ArrayList<Human> humans = new ArrayList<>();
        try {
            String sql = "SELECT h.humanid, h.humanname, h.humandob, h.humangender,ht.typeid, ht.typename from Human h  join HumanType ht ON h.typeid = ht.typeid";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Human h = new Human();
                h.setID(rs.getInt("humanid"));
                h.setName(rs.getString("humanname"));
                h.setDob(rs.getDate("humandob"));
                h.setGender(rs.getString("humangender"));
                HumanType ht = new HumanType();
                ht.setTypeiD(rs.getInt("typeid"));
                ht.setName(rs.getString("typename"));
                h.setType(ht);
                humans.add(h);
            }
            rs.close();
      
        } catch (SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
        return humans;
    }
    public void insertHuman(Human h) {
    String sql = "INSERT INTO Human(humanname, humandob, humangender, typeid) VALUES (?, ?, ?, ?)";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setString(1, h.getName());
        ps.setDate(2, h.getDob());  // Dob là java.sql.Date rồi nên dùng trực tiếp
        ps.setString(3, h.getGender());
        ps.setInt(4, h.getType().getTypeiD());
        ps.executeUpdate();
        connection.commit();
    } catch (SQLException ex) {
        Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
    }
}
public void deleteHuman(int humanID) {
    String sql = "DELETE FROM Human WHERE humanid = ?";
    try {
        PreparedStatement ps = connection.prepareStatement(sql);
        ps.setInt(1, humanID);
        ps.executeUpdate();
    } catch (SQLException ex) {
        Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
    }
}
public ArrayList<Human> getHumansByTypeAndKeyword(int typeId, String keyword) {
    ArrayList<Human> humans = new ArrayList<>();
    try {
        String sql = "SELECT h.humanid, h.humanname, h.humandob, h.humangender, ht.typeid, ht.typename " +
                     "FROM Human h JOIN HumanType ht ON h.typeid = ht.typeid " +
                     "WHERE (? = 0 OR ht.typeid = ?) AND h.humanname LIKE ?";

        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, typeId);
        statement.setInt(2, typeId);
        statement.setString(3, "%" + keyword + "%");

        ResultSet rs = statement.executeQuery();

        while (rs.next()) {
            Human h = new Human();
            h.setID(rs.getInt("humanid"));
            h.setName(rs.getString("humanname"));
            h.setDob(rs.getDate("humandob"));
            h.setGender(rs.getString("humangender"));
            HumanType ht = new HumanType();
            ht.setTypeiD(rs.getInt("typeid"));
            ht.setName(rs.getString("typename"));
            h.setType(ht);
            humans.add(h);
        }
        rs.close();

    } catch (SQLException ex) {
        Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
    }
    return humans;
}
public ArrayList<Human> getAllHumans() {
    ArrayList<Human> list = new ArrayList<>();
    String sql = "SELECT * FROM Human"; // hoặc JOIN nếu cần type name

    try {
        PreparedStatement st = connection.prepareStatement(sql);
        ResultSet rs = st.executeQuery();
        while (rs.next()) {
            Human h = new Human();
            h.setID(rs.getInt("id"));
            h.setName(rs.getString("name"));
            h.setDob(rs.getDate("dob"));
            h.setGender(rs.getString("gender"));

            HumanType ht = new HumanType();
            ht.setTypeiD(rs.getInt("typeid"));
            // set thêm name nếu JOIN

            h.setType(ht);
            list.add(h);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
}
