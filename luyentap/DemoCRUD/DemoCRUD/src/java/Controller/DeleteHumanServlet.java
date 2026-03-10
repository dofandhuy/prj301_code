package Controller;

import DAO.HumanDAO;
import Entity.Human;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;

@WebServlet(name = "DeleteHumanServlet", urlPatterns = {"/DeleteHumanServlet"})
public class DeleteHumanServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int humanid = Integer.parseInt(request.getParameter("humanid"));

        HumanDAO dao = new HumanDAO();
        dao.deleteHumanByID(humanid);
        response.sendRedirect("ShowHumanServlet"); // load lại danh sách
    }
}
