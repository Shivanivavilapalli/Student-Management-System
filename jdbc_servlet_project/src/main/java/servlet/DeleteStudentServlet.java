package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        StudentDAO dao = new StudentDAO();

        if(dao.deleteStudent(id)) {

            response.setContentType("text/html");

            PrintWriter out = response.getWriter();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Delete Success</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;background:linear-gradient(135deg,#ff416c,#ff4b2b);display:flex;justify-content:center;align-items:center;height:100vh;margin:0;}");
            out.println(".card{background:white;padding:40px;border-radius:20px;text-align:center;box-shadow:0 10px 25px rgba(0,0,0,0.3);animation:pop 0.8s ease;}");
            out.println("h1{color:red;}");
            out.println("@keyframes pop{from{transform:scale(0.5);opacity:0;}to{transform:scale(1);opacity:1;}}");
            out.println("</style>");

            out.println("<script>");
            out.println("setTimeout(function(){");
            out.println("window.location='viewStudents';");
            out.println("},2000);");
            out.println("</script>");

            out.println("</head>");
            out.println("<body>");

            out.println("<div class='card'>");
            out.println("<h1>🗑 Student Deleted Successfully</h1>");
            out.println("<p>Redirecting to Student List...</p>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } else {

            response.getWriter().println("Delete Failed");
        }
    }
}