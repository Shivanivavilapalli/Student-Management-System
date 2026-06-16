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

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String name = request.getParameter("name");

        String username = request.getParameter("username");

        String phone = request.getParameter("phone");

        Student s = new Student();

        s.setId(id);
        s.setName(name);
        s.setUsername(username);
        s.setPhone(phone);

        StudentDAO dao = new StudentDAO();

        if(dao.updateStudent(s)) {

            response.setContentType("text/html");

            PrintWriter out = response.getWriter();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Update Success</title>");

            out.println("<style>");
            out.println("body{font-family:Arial;background:linear-gradient(135deg,#11998e,#38ef7d);display:flex;justify-content:center;align-items:center;height:100vh;margin:0;}");
            out.println(".card{background:white;padding:40px;border-radius:20px;text-align:center;box-shadow:0 10px 25px rgba(0,0,0,0.3);animation:pop 0.8s ease;}");
            out.println("h1{color:green;}");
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
            out.println("<h1>✓ Student Updated Successfully</h1>");
            out.println("<p>Redirecting to Student List...</p>");
            out.println("</div>");

            out.println("</body>");
            out.println("</html>");

        } else {

            response.getWriter().println("Update Failed");
        }
    }
}