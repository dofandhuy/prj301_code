/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Human;
import model.HumanType;

/**
 *
 * @author FPT 1174
 */
public class DBContext {

    public Connection connect;

    public DBContext() {
        String user = "sa";
        String pass = "123";
        String url = "jdbc:sqlserver://localhost:1433;databaseName=Human";
        String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
        try {
            Class.forName(driver);
            connect = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public ArrayList<Human> getHuman() {
        ArrayList<Human> humans = new ArrayList<>();
        try {
            String query = "select h.humanid,h.humanName,h.humanDOB,h.humanGender,ht.typeid ,ht.typeName from Human h\n"
                    + "join HumanType ht on h.typeid = ht.typeid";
            PreparedStatement stm = connect.prepareStatement(query);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Human h = new Human();
                h.setID(rs.getInt("humanid"));
                h.setName(rs.getString("humanName"));
                h.setDob(rs.getDate("humanDOB"));
                h.setGender(rs.getString("humanGender"));

                HumanType ht = new HumanType();
                ht.setTypeID(rs.getInt("typeid"));
                ht.setTypeName(rs.getString("typeName"));

                h.setType(ht);

                humans.add(h);
            }
            rs.close();
        } catch (Exception e) {

        }
        return humans;
    }

    public ArrayList<HumanType> getHumanTypes() {
        ArrayList<HumanType> humanTypes = new ArrayList<>();
        try {
            String query = "select HumanType.typeid,HumanType.typeName from HumanType";
            PreparedStatement stm = connect.prepareStatement(query);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                HumanType ht = new HumanType();
                ht.setTypeID(rs.getInt("typeid"));
                ht.setTypeName(rs.getString("typeName"));

                humanTypes.add(ht);
            }
            rs.close();
        } catch (Exception e) {
        }
        return humanTypes;
    }

    public ArrayList<Human> getHumanById(int id) {
        ArrayList<Human> humans = new ArrayList<>();
        if (id == 0) {
            return getHuman();
        }
        try {
            String query = "select h.humanid,h.humanName,h.humanDOB,h.humanGender,ht.typeid ,ht.typeName from Human h\n"
                    + "join HumanType ht on h.typeid = ht.typeid where h.humanid = " + id;
            PreparedStatement stm = connect.prepareStatement(query);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                Human h = new Human();
                h.setID(rs.getInt("humanid"));
                h.setName(rs.getString("humanName"));
                h.setDob(rs.getDate("humanDOB"));
                h.setGender(rs.getString("humanGender"));

                HumanType ht = new HumanType();
                ht.setTypeID(rs.getInt("typeid"));
                ht.setTypeName(rs.getString("typeName"));

                h.setType(ht);

                humans.add(h);
            }
            rs.close();
        } catch (Exception e) {
        }
        return humans;
    }

    public int deleteHuman(int id) {
        String query = "delete from Human where humanid=?";
        try {
            PreparedStatement stm = connect.prepareStatement(query);
            stm.setInt(1, id);
            int i = stm.executeUpdate();
            return i;

        } catch (Exception e) {
        }
        return 0;

    }
}
