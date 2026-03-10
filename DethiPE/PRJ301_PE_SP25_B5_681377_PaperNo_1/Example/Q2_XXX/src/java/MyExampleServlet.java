import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/myexam")
public class MyExampleServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String str = request.getParameter("str");
        String action = request.getParameter("action");
        String result = "";
        String error = "";

        HttpSession session = request.getSession();
        List<String[]> history = (List<String[]>) session.getAttribute("history");
        if (history == null) {
            history = new ArrayList<>();
            session.setAttribute("history", history);
        }

        if ("MIN WORD".equals(action)) {
            if (str == null || str.trim().isEmpty()) {
                error = "You must input string str";
            } else {
                String[] words = str.trim().split("\\s+");
                int minLen = Arrays.stream(words)
                        .mapToInt(String::length)
                        .min()
                        .orElse(0);

                StringBuilder sb = new StringBuilder();
                for (String word : words) {
                    if (word.length() == minLen) {
                        sb.append(word).append(", ");
                    }
                }
                result = sb.toString().replaceAll(", $", "");
                history.add(new String[]{str, result});
            }
        } else if ("SORT".equals(action)) {
            history.sort((a, b) -> b[0].compareToIgnoreCase(a[0]));
        }

        request.setAttribute("str", str);
        request.setAttribute("result", result);
        request.setAttribute("error", error);
        request.setAttribute("history", history);

        request.getRequestDispatcher("MyExam.jsp").forward(request, response);
    }
}
