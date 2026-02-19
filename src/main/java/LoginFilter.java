import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebFilter("/login")

public class LoginFilter implements Filter {

    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
                         throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String user = req.getParameter("userid");
        String pass = req.getParameter("password");

        if ("admin".equals(user) && "1234".equals(pass)) {

            chain.doFilter(request, response);  // valid → go to servlet

        } else {

            res.setContentType("text/html");
            PrintWriter out = res.getWriter();
            out.println("<h3>Invalid User ID or Password</h3>");

            RequestDispatcher rd =
                    request.getRequestDispatcher("login.html");
            rd.include(request, response);
        }
    }
}
