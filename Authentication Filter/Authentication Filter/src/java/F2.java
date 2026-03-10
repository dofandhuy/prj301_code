
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import java.io.IOException;
import java.io.PrintWriter;


@WebFilter(filterName = "f2", urlPatterns = {"/servlet1"})
public class F2 implements Filter {
    
   @Override
public void init(FilterConfig arg0) throws ServletException {}  
      
@Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String name = req.getParameter("name");

        if (name != null && name.matches("^[A-Za-z].*")) {
            chain.doFilter(req, resp);
        } else {
            out.print("Tên bắt đầu bằng chữ cái");  
    RequestDispatcher rd=req.getRequestDispatcher("index.html");  
    rd.include(req, resp); 
        }
    }
}

    
    
