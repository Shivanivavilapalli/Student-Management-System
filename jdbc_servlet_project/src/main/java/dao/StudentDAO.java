package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Student;
import util.DBConnections;

public class StudentDAO {

    public boolean saveStudent(Student s) {

        try {

        	Connection con = DBConnections.getConnection();

        	System.out.println("Connection = " + con);

        	String sql = "insert into student(name,username,password,phone) values(?,?,?,?)";

        	PreparedStatement ps = con.prepareStatement(sql);

        	ps.setString(1, s.getName());
        	ps.setString(2, s.getUsername());
        	ps.setString(3, s.getPassword());
        	ps.setString(4, s.getPhone());

        	int rows = ps.executeUpdate();

        	System.out.println("Rows Inserted = " + rows);

        	return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
        
       
    }
    public boolean validateLogin(String username,String password) {

        try {

            Connection con = DBConnections.getConnection();

            String sql =
                "select * from student where username=? and password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = DBConnections.getConnection();

            String sql = "select * from student";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setUsername(rs.getString("username"));
                s.setPassword(rs.getString("password"));
                s.setPhone(rs.getString("phone"));

                list.add(s);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public boolean deleteStudent(int id) {
        try {
            Connection con = DBConnections.getConnection();

            String sql = "delete from student where id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public Student getStudentById(int id) {

        Student s = new Student();

        try {

            Connection con = DBConnections.getConnection();

            String sql = "select * from student where id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setUsername(rs.getString("username"));
                s.setPassword(rs.getString("password"));
                s.setPhone(rs.getString("phone"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return s;
    }
    public boolean updateStudent(Student s) {

        try {

            Connection con = DBConnections.getConnection();

            String sql =
                "update student set name=?,username=?,phone=? where id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getUsername());
            ps.setString(3, s.getPhone());
            ps.setInt(4, s.getId());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean resetPassword(String username, String newPassword) {

        try {

            Connection con = DBConnections.getConnection();

            String sql =
                    "update student set password=? where username=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, newPassword);
            ps.setString(2, username);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}