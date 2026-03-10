/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Context;

/**
 *
 * @author Ngoc Huy
 */

import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnectServlet{
    private static final String JDBC_URL = "jdbc:sqlserver://localhost:1433;databaseName=Human";
    private static final String JDBC_USER = "sa";
    private static final String JDBC_PASSWORD = "123";

    public Connection getConnection() throws Exception {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
    }
}

