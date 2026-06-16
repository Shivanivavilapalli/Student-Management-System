package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/forgotPassword")
public class ForgotPasswordServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username =
                request.getParameter("username");

        String newPassword =
                request.getParameter("newPassword");

        StudentDAO dao = new StudentDAO();

        boolean result =
                dao.resetPassword(username, newPassword);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        if(result) {

            out.println("<script>");
            out.println("alert('Password Reset Successfully');");
            out.println("window.location='login.html';");
            out.println("</script>");

        } else {

            out.println("<script>");
            out.println("alert('Username Not Found');");
            out.println("window.location='forgotpassword.html';");
            out.println("</script>");
        }
    }
}