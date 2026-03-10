/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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

    Connection connection;

    public DBContext() {
        try {
            String user = "sa";
            String pass = "123";
            String url = "jdbc:sqlserver://localhost:1433;databaseName=Human";
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            connection = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);

        }
    }
//  public  static void main(String[] args){
//     DBContext db= new DBContext();
//     
//     if (db.connection != null) {
//            System.out.println("Connected");
//        }
//  }

    public ArrayList<HumanType> getTypes() {
        ArrayList<HumanType> types = new ArrayList<>();
        try {
            String sql = "SELECT [typeid]\n"
                    + "        ,[typename]\n"
                    + "  FROM [HumanType]";
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                HumanType ht = new HumanType();
                ht.setTypeiD(rs.getInt("typeid"));
                ht.setName(rs.getString("typename"));
                types.add(ht);
            }
        } catch  (SQLException ex){
            Logger.getLogger(DBContext.class.getName()).log(Level.SEVERE, null, ex);
            }
            return types;
        }
    }
