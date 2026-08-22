package controller;

import entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.StudentService;

import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        email = email.toLowerCase();
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        StudentService ser = new StudentService();
        Cookie cookie=new Cookie("email",email);
        resp.addCookie(cookie );
        Student login=ser.login(email,password);
        if(login!=null){
            System.out.println(login);
//            resp.getWriter().println();
            resp.sendRedirect(req.getContextPath()+"/Home.html");
        }else{
            resp.sendRedirect(req.getContextPath()+"/login.html");
        }
    }
}
