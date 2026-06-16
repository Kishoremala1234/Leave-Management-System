package main;

import java.util.Scanner;

import dao.AdminDAO;
import dao.StudentDAO;
import dao.LeaveRequestDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AdminDAO adminDAO = new AdminDAO();
        StudentDAO studentDAO = new StudentDAO();
        LeaveRequestDAO leaveDAO = new LeaveRequestDAO();

        while (true) {

            System.out.println("\n===== LEAVE MANAGEMENT SYSTEM =====");
            System.out.println("1. Admin Login");
            System.out.println("2. Student Login");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Username: ");
                    String username = sc.nextLine();

                    System.out.print("Password: ");
                    String adminPassword = sc.nextLine();

                    if (adminDAO.login(username, adminPassword)) {

                        System.out.println("Admin Login Successful!");

                        while (true) {

                            System.out.println("\n===== ADMIN MENU =====");
                            System.out.println("1. View Students");
                            System.out.println("2. View Leave Requests");
                            System.out.println("3. Approve Leave");
                            System.out.println("4. Reject Leave");
                            System.out.println("5. Logout");

                            System.out.print("Enter Choice: ");
                            int adminChoice = sc.nextInt();
                            sc.nextLine();

                            switch (adminChoice) {

                                case 1:
                                    studentDAO.viewStudents();
                                    break;

                                case 2:
                                    leaveDAO.viewLeaveRequests();
                                    break;

                                case 3:

                                    System.out.print("Enter Leave ID: ");
                                    int approveId = sc.nextInt();
                                    sc.nextLine();

                                    leaveDAO.approveLeave(approveId);
                                    break;

                                case 4:

                                    System.out.print("Enter Leave ID: ");
                                    int rejectId = sc.nextInt();
                                    sc.nextLine();

                                    leaveDAO.rejectLeave(rejectId);
                                    break;

                                case 5:
                                    System.out.println("Logged Out Successfully!");
                                    break;

                                default:
                                    System.out.println("Invalid Choice!");
                            }

                            if (adminChoice == 5) {
                                break;
                            }
                        }

                    } else {

                        System.out.println("Invalid Username or Password!");
                    }

                    break;

                case 2:

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    if (studentDAO.login(email, password)) {

                        int studentId =
                                studentDAO.getStudentId(email);

                        System.out.println("Student Login Successful!");

                        while (true) {

                            System.out.println("\n===== STUDENT MENU =====");
                            System.out.println("1. Apply Leave");
                            System.out.println("2. View My Leaves");
                            System.out.println("3. Logout");

                            System.out.print("Enter Choice: ");
                            int studentChoice = sc.nextInt();
                            sc.nextLine();

                            switch (studentChoice) {

                                case 1:

                                    System.out.print("Reason: ");
                                    String reason = sc.nextLine();

                                    System.out.print("From Date (YYYY-MM-DD): ");
                                    String fromDate = sc.nextLine();

                                    System.out.print("To Date (YYYY-MM-DD): ");
                                    String toDate = sc.nextLine();

                                    leaveDAO.applyLeave(
                                            studentId,
                                            reason,
                                            fromDate,
                                            toDate);

                                    break;

                                case 2:

                                    leaveDAO.viewMyLeaves(studentId);

                                    break;

                                case 3:

                                    System.out.println("Logged Out Successfully!");
                                    break;

                                default:

                                    System.out.println("Invalid Choice!");
                            }

                            if (studentChoice == 3) {
                                break;
                            }
                        }

                    } else {

                        System.out.println("Invalid Email or Password!");
                    }

                    break;

                case 3:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}