package DAO;

import Context.DBContext;
import Entity.Role;
import Entity.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DAO {

    // Đăng nhập
    public User signIn(String email, String password) {
        String sql = "SELECT u.UserID, u.Username, u.PasswordHash, u.Email, u.FullName, "
                + "u.Avatar, u.ContactInfo, u.Status, u.CreatedAt, r.RoleID, r.RoleName "
                + "FROM Users u JOIN Roles r ON u.RoleID = r.RoleID "
                + "WHERE u.Email = ? AND u.PasswordHash = ? AND u.Status = 1";

        try (Connection conn = new DBContext().getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Role role = new Role(rs.getInt("RoleID"), rs.getString("RoleName"));
                return new User(
                        rs.getInt("UserID"),
                        rs.getString("Username"),
                        rs.getString("PasswordHash"),
                        rs.getString("Email"),
                        rs.getString("FullName"),
                        rs.getString("Avatar"),
                        rs.getString("ContactInfo"),
                        role,
                        rs.getBoolean("Status"),
                        rs.getTimestamp("CreatedAt")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Kiểm tra email tồn tại
    public boolean existsByEmail(String email) {
        String sql = "SELECT 1 FROM Users WHERE Email = ?";
        try (Connection conn = new DBContext().getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Đăng ký
    public boolean signUp(User user) {
        String sql = "INSERT INTO Users (Username, PasswordHash, Email, FullName, Avatar, ContactInfo, RoleID, Status, CreatedAt) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, GETDATE())";

        try (Connection conn = new DBContext().getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPasswordHash());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getFullName());
            ps.setString(5, user.getAvatar());
            ps.setString(6, user.getContactInfo());
            ps.setInt(7, user.getRole().getRoleID());
            ps.setBoolean(8, user.isStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public User getUserByEmail(String email) {
        String sql = "SELECT u.UserID, u.Username, u.Email, u.PasswordHash, u.FullName, u.Avatar, "
                + "u.ContactInfo, u.Status, r.RoleID, r.RoleName "
                + "FROM Users u JOIN Roles r ON u.RoleID = r.RoleID WHERE u.Email = ?";
        try (Connection conn = new DBContext().getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserID(rs.getInt("UserID"));
                    user.setUsername(rs.getString("Username"));
                    user.setEmail(rs.getString("Email"));
                    user.setPasswordHash(rs.getString("PasswordHash"));
                    user.setFullName(rs.getString("FullName"));
                    user.setAvatar(rs.getString("Avatar"));
                    user.setContactInfo(rs.getString("ContactInfo"));
                    user.setStatus(rs.getBoolean("Status"));
                    user.setRole(new Role(rs.getInt("RoleID"), rs.getString("RoleName")));
                    return user;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Role> getAllRoles() {
        List<Role> list = new ArrayList<>();
        String sql = "SELECT RoleID, RoleName FROM Roles";
        try (
                Connection conn = new DBContext().getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Role(rs.getInt("RoleID"), rs.getString("RoleName")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
