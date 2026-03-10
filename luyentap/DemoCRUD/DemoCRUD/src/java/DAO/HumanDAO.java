package DAO;

import Context.DBConnectServlet;
import Entity.Human;
import Entity.HumanType;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

public class HumanDAO {

    // Thêm một đối tượng Human vào bảng Human trong CSDL
    public void addHuman(Human h) {
        String sql = "INSERT INTO Human (humanname, humandob, humangender, typeid) VALUES (?, ?, ?, ?)";
        try (Connection conn = new DBConnectServlet().getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Thiết lập giá trị cho các tham số ?
            ps.setString(1, h.getHumanname());           // tên người
            ps.setDate(2, (Date) h.getHumandob());       // ngày sinh
            ps.setString(3, h.getHumangender());         // giới tính
            ps.setInt(4, h.getTypeid());                 // mã loại

            // Thực thi câu lệnh INSERT
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Lấy toàn bộ danh sách Human (kèm theo tên loại từ bảng HumanType)
    public List<Human> getAllHuman() {
        List<Human> list = new ArrayList<>();
        String sql = "SELECT h.humanid, h.humanname, h.humandob, h.humangender, h.typeid, t.typename "
                   + "FROM Human h JOIN HumanType t ON h.typeid = t.typeid";

        try (Connection conn = new DBConnectServlet().getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql); 
             ResultSet rs = ps.executeQuery()) {

            // Lặp qua kết quả trả về từ truy vấn
            while (rs.next()) {
                Human h = new Human();
                h.setHumanid(rs.getInt("humanid"));
                h.setHumanname(rs.getString("humanname"));
                h.setHumandob(rs.getDate("humandob"));
                h.setHumangender(rs.getString("humangender"));
                h.setTypeid(rs.getInt("typeid"));

                // Lấy thông tin loại và gán vào HumanType
                HumanType ht = new HumanType();
                ht.setTypeid(rs.getInt("typeid"));
                ht.setTypename(rs.getString("typename"));
                h.setHumantype(ht); // set vào Human

                list.add(h); // thêm vào danh sách
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list; // trả về danh sách Human
    }

    // Trả về một Human theo ID (dùng cho edit hoặc chi tiết)
    public Human getHumanById(int id) {
        String sql = "SELECT * FROM Human WHERE humanid = ?";
        try (Connection conn = new DBConnectServlet().getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id); // gán ID
            ResultSet rs = ps.executeQuery(); // thực hiện SELECT

            if (rs.next()) {
                Human h = new Human();
                h.setHumanid(rs.getInt("humanid"));
                h.setHumanname(rs.getString("humanname"));
                h.setHumandob(rs.getDate("humandob"));
                h.setHumangender(rs.getString("humangender"));
                h.setTypeid(rs.getInt("typeid"));
                return h;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // không tìm thấy thì trả về null
    }

    // Cập nhật thông tin một Human theo ID
    public void updateHuman(Human h) {
        String sql = "UPDATE Human SET humanname=?, humandob=?, humangender=?, typeid=? WHERE humanid=?";
        try (Connection conn = new DBConnectServlet().getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Thiết lập các tham số cho câu lệnh UPDATE
            ps.setString(1, h.getHumanname());
            ps.setDate(2, (Date) h.getHumandob());
            ps.setString(3, h.getHumangender());
            ps.setInt(4, h.getTypeid());
            ps.setInt(5, h.getHumanid());

            ps.executeUpdate(); // thực thi cập nhật

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Xóa một Human theo ID
    public void deleteHumanByID(int id) {
        String sql = "DELETE FROM Human WHERE humanid = ?";
        try (Connection conn = new DBConnectServlet().getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id); // gán ID cần xóa
            ps.executeUpdate(); // thực hiện DELETE

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
