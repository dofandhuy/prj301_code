/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity.DAO;

import dal.DBContext;
import Entity.User;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DAO extends DBContext {

    public List<User> getAll(String name, String pass) {
        List<User> list = new ArrayList<>();
        String query = "select * from Users\n"
                + "where [Account] = ?\n"
                + "and [Password] = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(query) ;
            ps.setString(1, "Account");
            ps.setInt(2, Integer.parseInt("Password"));
             ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                 User e = new User(rs.getString(1),
                        rs.getInt(2));
                 list.add(e);
                 
            }
        
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
