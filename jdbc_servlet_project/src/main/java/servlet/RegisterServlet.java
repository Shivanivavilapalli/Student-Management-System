package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

	protected void doPost(
	        HttpServletRequest request,
	        HttpServletResponse response)
	        throws ServletException, IOException {

	    String name = request.getParameter("name");
	    String username = request.getParameter("username");
	    String password = request.getParameter("password");
	    String phone = request.getParameter("phone");

	    Student s = new Student(name, username, password, phone);

	    StudentDAO dao = new StudentDAO();

	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();

	    if(dao.saveStudent(s)) {

	        out.println("<html>");
	        out.println("<head>");
	        out.println("<title>Success</title>");
	        out.println("<style>");
	        out.println("body{font-family:Arial;background:linear-gradient(135deg,#667eea,#764ba2);display:flex;justify-content:center;align-items:center;height:100vh;margin:0;}");
	        out.println(".card{background:white;padding:40px;border-radius:20px;text-align:center;box-shadow:0 10px 25px rgba(0,0,0,0.3);animation:pop 0.8s ease;}");
	        out.println("h1{color:green;}");
	        out.println("a{display:inline-block;margin-top:15px;padding:10px 20px;background:#667eea;color:white;text-decoration:none;border-radius:8px;}");
	        out.println("@keyframes pop{from{transform:scale(0.5);opacity:0;}to{transform:scale(1);opacity:1;}}");
	        out.println("</style>");
	        out.println("</head>");
	        out.println("<body>");

	        out.println("<div class='card'>");
	        out.println("<h1>✓ Registration Successful</h1>");
	        out.println("<p>Your account has been created successfully.</p>");
	        out.println("<a href='login.html'>Go To Login</a>");
	        out.println("</div>");

	        out.println("</body>");
	        out.println("</html>");
	    }
	    else {

	        out.println("<html>");
	        out.println("<body style='font-family:Arial;text-align:center;padding-top:100px;'>");
	        out.println("<h1 style='color:red;'>✗ Registration Failed</h1>");
	        out.println("<a href='register.html'>Try Again</a>");
	        out.println("</body>");
	        out.println("</html>");
	    }
	}
}