package controller;

import dal.DBContext;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Human;
import model.HumanType;

@WebServlet(name = "ListController", urlPatterns = {"/List"})
public class ListController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        DBContext db = new DBContext();
        ArrayList<Human> humans = db.getHumans();
        ArrayList<HumanType> humanTypes = db.getTypes();
        request.setAttribute("humans", humans);
        request.setAttribute("humanTypes", humanTypes);
        request.getRequestDispatcher("human.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
DBContext db = new DBContext();

        ArrayList<Human> humans = db.getAllHumans(); // hoặc db.searchHuman(null, 0)
        ArrayList<HumanType> humanTypes = db.getTypes();

        request.setAttribute("humans", humans);
        request.setAttribute("humanTypes", humanTypes);

        request.setAttribute("selectedType", 0); // mặc định ALL
        request.setAttribute("keyword", ""); // mặc định rỗng
        request.getRequestDispatcher("human.jsp").forward(request, response);
    
// processRequest(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }


    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
