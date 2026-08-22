package service;

import entity.Student;

import java.sql.*;
import java.sql.ResultSet;

public class StudentService {
    private static Connection con=null;
    static {
        try {

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con= DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb","root","Pravat@123");
                //System.out.println("database connected sucessfully");
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public Connection register(Student student){
        String sql="insert into students values(?,?,?,?,?)";
        try {
            PreparedStatement prt = con.prepareStatement(sql);
            prt.setInt(1, student.getId());
            prt.setString(2, student.getName());
            prt.setString(3, student.getEmail());
            prt.setInt(4, student.getRegd());
            prt.setString(5,student.getPassword());

            int result= prt.executeUpdate();

            if(result>0){
                System.out.println("Student registered sucessfully");
            }
            prt.close();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return con;
    }

    public Student login(String email,String password){
        String sql ="select * from students where email = ? and password = ?";
        try {
            PreparedStatement ps =con.prepareStatement(sql);
            Student student=new Student();
            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs =ps.executeQuery();

            if(rs.next()){
                student.setId(rs.getInt(1));
                student.setName(rs.getString(2));
                student.setEmail(rs.getString(3));
                student.setRegd(rs.getInt(4));
                student.setPassword(rs.getString(5));
                return student;
            }else{
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    public boolean login(String email, String password) {
//        String sql= "select * from students where email = ? and password = ?";
//        try {
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1,email);
//            ps.setString(2,password);
//
//            ResultSet rs=ps.executeQuery();
//            if (rs.next()) {
//                return true;
//            }
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//        return false;
//    }
}

//prt.setInt(1, student.getId());
//prt.setString(2, student.getName());
//prt.setString(3, student.getEmail());
//prt.setInt(4, student.getRegd());
