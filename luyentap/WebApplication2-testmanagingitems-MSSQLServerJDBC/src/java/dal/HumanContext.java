/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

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
 * chứa method kết nối CSDL
 */
public class HumanContext extends DBContext {

    // lấy tất cả human trong DB
    public ArrayList<Human> getHumans() {
        ArrayList<Human> humans = new ArrayList<>();
        try {
            String sql = "SELECT h.humanid, h.humanname,h.humandob;h.humangender,ht.typeid,ht.typename"
                    + "FROM Human h INNER JOIN HumanType  ht ON h.typid=ht.typeid";

            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Human h = new Human();
                h.setID(rs.getInt("humanid"));
                h.setName(rs.getString("humanname"));
                h.setDob(rs.getDate("humandob"));
                h.setGender(rs.getBoolean("humangender"));

                HumanType ht = new HumanType();
                ht.setTypeiD(rs.getInt("typeid"));
                ht.setName(rs.getString("typename"));
                h.setType(ht);
                humans.add(h);

            }
        } catch (SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
        }
        return humans;
    }

    // lấy tất cả HumanTYpe trong DB
}
