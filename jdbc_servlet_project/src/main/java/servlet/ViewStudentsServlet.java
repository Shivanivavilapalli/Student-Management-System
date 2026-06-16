package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;

@WebServlet("/viewStudents")
public class ViewStudentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        StudentDAO dao = new StudentDAO();
        List<Student> list = dao.getAllStudents();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Student Dashboard</title>");

        out.println("<style>");

        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;}");

        out.println("body{background:linear-gradient(135deg,#667eea,#764ba2);min-height:100vh;padding:30px;}");

        out.println(".navbar{background:white;padding:15px 30px;border-radius:15px;display:flex;justify-content:space-between;align-items:center;box-shadow:0 5px 15px rgba(0,0,0,0.2);}");

        out.println(".logo{font-size:28px;font-weight:bold;color:#667eea;}");

        out.println(".btn{background:#667eea;color:white;padding:10px 18px;text-decoration:none;border-radius:8px;font-weight:bold;}");

        out.println(".container{margin-top:30px;background:white;padding:25px;border-radius:20px;box-shadow:0 10px 25px rgba(0,0,0,0.3);animation:slideUp 1s ease;}");

        out.println("@keyframes slideUp{from{opacity:0;transform:translateY(50px);}to{opacity:1;transform:translateY(0);}}");

        out.println("h2{text-align:center;color:#333;margin-bottom:20px;}");

        out.println("table{width:100%;border-collapse:collapse;}");

        out.println("th{background:#667eea;color:white;padding:15px;}");

        out.println("td{padding:15px;text-align:center;border-bottom:1px solid #ddd;}");

        out.println("tr:hover{background:#f5f5f5;}");

        out.println(".delete{background:#ff4d4d;color:white;padding:8px 14px;border-radius:6px;text-decoration:none;}");

        out.println(".update{background:#28a745;color:white;padding:8px 14px;border-radius:6px;text-decoration:none;}");

        out.println(".footer{text-align:center;color:white;margin-top:20px;}");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        // Navbar
        out.println("<div class='navbar'>");
        out.println("<div class='logo'>🎓 Student Management System</div>");
        out.println("<div>");
        out.println("<a href='register.html' class='btn'>+ Add Student</a>");
        out.println("</div>");
        out.println("</div>");

        // Table Container
        out.println("<div class='container'>");

        out.println("<h2>Student Records</h2>");

        out.println("<table>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Username</th>");
        out.println("<th>Phone</th>");
        out.println("<th>Update</th>");
        out.println("<th>Delete</th>");
        out.println("</tr>");

        for(Student s : list) {

            out.println("<tr>");

            out.println("<td>"+s.getId()+"</td>");
            out.println("<td>"+s.getName()+"</td>");
            out.println("<td>"+s.getUsername()+"</td>");
            out.println("<td>"+s.getPhone()+"</td>");

            out.println("<td>");
            out.println("<a class='update' href='editStudent?id="
                    + s.getId()
                    + "'>✏ Update</a>");
            out.println("</td>");

            out.println("<td>");
            out.println("<a class='delete' onclick=\"return confirm('Are you sure you want to delete this student?')\" href='deleteStudent?id="
                    + s.getId()
                    + "'>🗑 Delete</a>");
            out.println("</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</div>");

        out.println("<div class='footer'>");
        out.println("<h3>CourseNest Student Management System</h3>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}