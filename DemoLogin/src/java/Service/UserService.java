package Service;

import DAO.DAO;
import Entity.User;
import java.security.MessageDigest;

public class UserService {
    private DAO userDAO = new DAO();

    // Validate dữ liệu đầu vào (backend)
    public String validateLoginInput(String email, String password) {
        if (email == null || email.trim().isEmpty()) {
            return "Email không được để trống!";
        }
        if (!email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) {
            return "Email không hợp lệ!";
        }
        if (password == null || password.trim().isEmpty()) {
            return "Mật khẩu không được để trống!";
        }
        if (password.length() < 6) {
            return "Mật khẩu phải có ít nhất 6 ký tự!";
        }
        return null; // Hợp lệ
    }

    // Xử lý login
    public User login(String email, String password) {
        String hashedPassword = hashPassword(password);
        return userDAO.signIn(email, hashedPassword);
    }

    // Hàm hash mật khẩu (MD5)
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashBytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
