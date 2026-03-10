package Controller;

import DAO.HumanDAO;
import Entity.Human;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;

@WebServlet(name = "EditHumanServlet", urlPatterns = {"/EditHumanServlet"})
public class EditHumanServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int humanid = Integer.parseInt(request.getParameter("humanid"));
        HumanDAO dao = new HumanDAO();
        Human h = dao.getHumanById(humanid); // bạn sẽ tạo hàm này trong DAO
        request.setAttribute("human", h);
        request.getRequestDispatcher("EditHuman.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int humanid = Integer.parseInt(request.getParameter("humanid"));
        String name = request.getParameter("humanname");
        Date dob = Date.valueOf(request.getParameter("humandob"));
        String gender = request.getParameter("humangender");
        int typeid = Integer.parseInt(request.getParameter("typeid"));

        Human h = new Human();
        h.setHumanid(humanid);
        h.setHumanname(name);
        h.setHumandob(dob);
        h.setHumangender(gender);
        h.setTypeid(typeid);

        HumanDAO dao = new HumanDAO();
        dao.updateHuman(h);

        response.sendRedirect("ShowHumanServlet"); // load lại danh sách
    }
}
