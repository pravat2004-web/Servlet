package controller;


import service.StudentService;
import entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class StudentController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id=req.getParameter("id");
        String uname =req.getParameter("username");
        String email=req.getParameter("email");
        String regd= req.getParameter("regd");
        String password=req.getParameter("password");
        System.out.println(id+" "+uname+" "+email+" "+" "+regd+" "+password);
        Student s1=new Student();
        s1.setId(Integer.parseInt(id));
        s1.setName(uname);
        s1.setEmail(email);
        s1.setRegd(Integer.parseInt(regd));
        s1.setPassword(password);
        StudentService service=new StudentService();
        service.register(s1);
        resp.sendRedirect("login.html");
    }
}
