
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

/**
 *
 * @author Admin
 */
public class DemoJDBCSE1953 {

    public static void main(String[] args) throws SQLException {
        String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
        String url = "jdbc:sqlserver://localhost:1433;databaseName=Cars;trustServerCertificate=true";
        String username = "sa";
        String password = "123";

        Connection conn = DriverManager.getConnection(url, username, password);
        if (conn != null) {
            System.out.println("Connected");
        }

        Statement stmt = conn.createStatement();
        //DeleteCar(stmt,10);
        int i=AddCar(conn,11,"Toyota") ;  
        
        System.out.println("i="+i);
        String sql = "SELECT * FROM Table_1";
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            System.out.println("Car" + rs.getInt("Carld") + "-" + rs.getString(2));
        }
        rs.close();
        stmt.close();
        conn.close();
    }
    public static int DeleteCar(Statement stmt,int id) throws SQLException{
        
        String sql = "Delete FROM Table_1 WHERE Carld="+id;
        int i = stmt.executeUpdate(sql);
        return i;
    }
     public static int AddCar(Connection conn,int id, String name) throws SQLException{
        
        String sql = "INSERT  INTO Table_1 VALUES(?,?)";
        PreparedStatement stmt=conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.setString(2,name);
        int i = stmt.executeUpdate();
        stmt.close();
        return i;
    }
}
