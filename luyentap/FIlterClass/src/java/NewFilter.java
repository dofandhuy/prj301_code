import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.*;

public class NewFilter implements Filter {

    public void init(FilterConfig filterConfig) throws ServletException {}

    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String name = req.getParameter("name");

        // Kiểm tra null và ký tự đầu tiên
        if (name != null && name.length() > 0 && Character.isLetter(name.charAt(0))) {
            chain.doFilter(req, resp); // hợp lệ → chuyển tiếp
        } else {
            out.print("Tên phải bắt đầu bằng một chữ cái!");
            RequestDispatcher rd = req.getRequestDispatcher("index.html");
            rd.include(req, resp);
        }
    }

    public void destroy() {}
}
