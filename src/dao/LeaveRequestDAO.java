package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import util.DBConnection;

public class LeaveRequestDAO {

    public void applyLeave(int studentId,
                           String reason,
                           String fromDate,
                           String toDate) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO leave_requests(student_id, reason, from_date, to_date) VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, studentId);
            ps.setString(2, reason);
            ps.setString(3, fromDate);
            ps.setString(4, toDate);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Leave Applied Successfully!");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void viewLeaveRequests() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM leave_requests";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("leave_id")
                                + " | "
                                + rs.getInt("student_id")
                                + " | "
                                + rs.getString("reason")
                                + " | "
                                + rs.getString("from_date")
                                + " | "
                                + rs.getString("to_date")
                                + " | "
                                + rs.getString("status")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void approveLeave(int leaveId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE leave_requests SET status='Approved' WHERE leave_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, leaveId);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Leave Approved Successfully!");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void rejectLeave(int leaveId) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE leave_requests SET status='Rejected' WHERE leave_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, leaveId);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Leave Rejected Successfully!");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void viewMyLeaves(int studentId) {

    try {

        Connection con =
                DBConnection.getConnection();

        String query =
                "SELECT * FROM leave_requests WHERE student_id=?";

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, studentId);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

            System.out.println(
                    rs.getInt("leave_id")
                    + " | "
                    + rs.getString("reason")
                    + " | "
                    + rs.getString("from_date")
                    + " | "
                    + rs.getString("to_date")
                    + " | "
                    + rs.getString("status"));
        }

    } catch(Exception e) {

        e.printStackTrace();
    }
}
}