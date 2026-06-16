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

@WebServlet("/editStudent")
public class EditStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        int id = Integer.parseInt(request.getParameter("id"));

        StudentDAO dao = new StudentDAO();

        Student s = dao.getStudentById(id);

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Update Student</title>");

        out.println("<style>");
        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;}");
        out.println("body{height:100vh;display:flex;justify-content:center;align-items:center;background:linear-gradient(-45deg,#667eea,#764ba2,#6dd5ed,#2193b0);background-size:400% 400%;animation:bg 10s ease infinite;}");
        out.println("@keyframes bg{0%{background-position:0% 50%;}50%{background-position:100% 50%;}100%{background-position:0% 50%;}}");

        out.println(".card{background:white;width:450px;padding:35px;border-radius:20px;box-shadow:0 10px 25px rgba(0,0,0,0.3);animation:slideUp 1s ease;}");

        out.println("@keyframes slideUp{from{opacity:0;transform:translateY(50px);}to{opacity:1;transform:translateY(0);}}");

        out.println("h2{text-align:center;color:#333;margin-bottom:20px;}");

        out.println("input{width:100%;padding:12px;margin:10px 0;border:1px solid #ccc;border-radius:10px;font-size:15px;}");

        out.println("input[type=submit]{background:#667eea;color:white;border:none;cursor:pointer;font-weight:bold;transition:.3s;}");

        out.println("input[type=submit]:hover{background:#5648c5;transform:scale(1.03);}");

        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='card'>");

        out.println("<h2>Update Student</h2>");

        out.println("<form action='updateStudent' method='post'>");

        out.println("<input type='hidden' name='id' value='" + s.getId() + "'>");

        out.println("<input type='text' name='name' value='" + s.getName() + "' placeholder='Enter Name'>");

        out.println("<input type='text' name='username' value='" + s.getUsername() + "' placeholder='Enter Username'>");

        out.println("<input type='text' name='phone' value='" + s.getPhone() + "' placeholder='Enter Phone'>");

        out.println("<input type='submit' value='Update Student'>");

        out.println("</form>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}