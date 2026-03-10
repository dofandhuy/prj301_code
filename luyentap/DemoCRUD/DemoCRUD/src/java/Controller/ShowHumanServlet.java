/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.HumanDAO;
import Entity.Human;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 *
 * @author Ngoc Huy
 */
@WebServlet(name = "ShowHumanServlet", urlPatterns = {"/ShowHumanServlet"})
public class ShowHumanServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HumanDAO dao = new HumanDAO();
        List<Human> list = dao.getAllHuman();
        request.setAttribute("humanList", list);
        request.getRequestDispatcher("ShowHuman.jsp").forward(request, response);
    }
}
