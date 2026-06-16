package servlet;

import java.io.IOException;

import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String password =
                request.getParameter("password");

        StudentDAO dao = new StudentDAO();

        if(dao.validateLogin(username, password)) {
            response.sendRedirect("Dashboard.html");
        } else {
        	response.setContentType("text/html");

            java.io.PrintWriter out = response.getWriter();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Login Failed</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;background:linear-gradient(135deg,#ff416c,#ff4b2b);display:flex;justify-content:center;align-items:center;height:100vh;margin:0;}");
            out.println(".card{background:white;padding:40px;border-radius:20px;text-align:center;box-shadow:0 10px 25px rgba(0,0,0,0.3);animation:pop 0.8s ease;}");
            out.println("h1{color:red;}");
            out.println("a{display:inline-block;margin-top:15px;padding:10px 20px;background:#667eea;color:white;text-decoration:none;border-radius:8px;}");
            out.println("@keyframes pop{from{transform:scale(0.5);opacity:0;}to{transform:scale(1);opacity:1;}}");
            out.println("</style>");

            out.println("</head>");
            out.println("<body>");

            out.println("<div class='card'>");
            out.println("<h1>❌ Login Failed</h1>");
            out.println("<p>Invalid Username or Password</p>");
            out.println("<a href='login.html'>Try Again</a>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");
        }
    }
}