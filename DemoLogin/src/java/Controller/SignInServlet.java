package Controller;

import Entity.User;
import Service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/signin")
public class SignInServlet extends HttpServlet {

    private UserService userService = new UserService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validate backend
        String error = userService.validateLoginInput(email, password);
        if (error != null) {
            request.setAttribute("mess", error);
            request.getRequestDispatcher("SignIn.jsp").forward(request, response);
            return;
        }

        // Thực hiện login
        User user = userService.login(email, password);

        if (user == null) {
            request.setAttribute("mess", "Email hoặc mật khẩu không chính xác!");
            request.getRequestDispatcher("SignIn.jsp").forward(request, response);
            return;
        }

        // Đăng nhập thành công
        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        response.sendRedirect("Welcome.jsp");
    }
}
