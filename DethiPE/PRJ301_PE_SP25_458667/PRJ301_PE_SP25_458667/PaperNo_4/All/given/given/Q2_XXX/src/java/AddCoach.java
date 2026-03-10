

import model.Coach;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.*;
import model.Coach;


@WebServlet(name = "AddCoach", urlPatterns = {"/add"})
public class AddCoach extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String code = request.getParameter("code");
        String name = request.getParameter("name");
        String position = request.getParameter("position");
        String expStr = request.getParameter("exp");

        String msg = null;
        int exp = 0;

        try {
            exp = Integer.parseInt(expStr);
        } catch (NumberFormatException e) {
            msg = "Experience must be a number!";
        }

        // Lấy danh sách coach từ session
        HttpSession session = request.getSession();
        List<Coach> coachList = (List<Coach>) session.getAttribute("coachList");
        if (coachList == null) {
            coachList = new ArrayList<>();
        }

        boolean existed = false;
        for (Coach c : coachList) {
            if (c.getCode().equalsIgnoreCase(code)) {
                msg = "Coach existed!";
                existed = true;
                break;
            }
        }

        if (msg == null && !existed) {
            Coach coach = new Coach(code, name, position, exp);
            coachList.add(coach);
            session.setAttribute("coachList", coachList);
        }

        // Gửi dữ liệu trở lại trang JSP
        request.setAttribute("coachList", coachList);
        request.setAttribute("msg", msg);

        // forward về JSP
        request.getRequestDispatcher("MyCoach.jsp").forward(request, response);
    }
}
