import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String user = request.getParameter("userid");
        String pass = request.getParameter("password");

        // Store user id as cookie
        Cookie cookie = new Cookie("userid", user);
        response.addCookie(cookie);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Login Successful</h2>");
        out.println("User ID: " + user + "<br>");
        out.println("Password: " + pass);
    }
}
