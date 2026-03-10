import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@WebServlet(urlPatterns = {"/exe"})
public class NewServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet NewServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet NewServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       doPost(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            HttpSession session = request.getSession();
    String word1 = request.getParameter("str");
    String option = request.getParameter("option");

    // Danh sách lịch sử (session)
    List<String[]> history = (List<String[]>) session.getAttribute("history");
    if (history == null) {
        history = new ArrayList<>();
         session.setAttribute("history", history);
    }

    boolean isExist = false;
    for (String[] item : history) {
        if (item[0].equals(word1) && item[1].equals(option)) {
            isExist = true;
            break;
        }
    }

    String result = "";
    String errorMessage = "";

    if (isExist) {
        errorMessage = "Execution existed!";
    } else {
        int count = 0;

        if ("Length of string".equals(option)) {
            count = word1.length();
        } else if ("Consonant character".equals(option)) {
            for (char c : word1.toLowerCase().toCharArray()) {
                if (Character.isLetter(c) && "aeiou".indexOf(c) == -1) {
                    count++;
                }
            }
        }

        result = String.valueOf(count);
        history.add(new String[]{word1, option, result});
        session.setAttribute("history", history);
    }

    // Gửi kết quả về lại JSP
    request.setAttribute("str", word1);
    request.setAttribute("result", result);
    request.setAttribute("errorMessage", errorMessage);
    request.getRequestDispatcher("MyExam.jsp").forward(request, response);
    }
  
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
