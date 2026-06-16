package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import util.DBConnection;

public class StudentDAO {

    public void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id")
                                + " | "
                                + rs.getString("name")
                                + " | "
                                + rs.getString("email")
                                + " | "
                                + rs.getString("department"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void addStudent(String name,
                           String email,
                           String password,
                           String department) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO students(name,email,password,department) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, department);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean login(String email,
                         String password) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM students WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    public int getStudentId(String email) {

    try {

        Connection con =
                DBConnection.getConnection();

        String query =
                "SELECT student_id FROM students WHERE email=?";

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setString(1, email);

        ResultSet rs =
                ps.executeQuery();

        if(rs.next()) {

            return rs.getInt("student_id");
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return -1;
}
}