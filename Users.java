package JdbcProjects.BankingManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Users {

    private Connection con;
    private Scanner sc;

    public Users(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    // register Method
    public void register(){
        sc.nextLine();
        System.out.println("Enter Full Name");
        String full_name = sc.nextLine();

        System.out.println("Enter Email");
        String email = sc.nextLine();

        System.out.println("Enter Password");
        String pass = sc.nextLine();

        if(users_exist(email)){
            System.out.println("User already Exists for this email Address");
            return;
        }

        String registerQuery = "INSERT INTO users(full_name, email, password) VALUES (?, ?, ?)";
        try{
            PreparedStatement ps = con.prepareStatement(registerQuery);

            ps.setString(1, full_name);
            ps.setString(2, email);
            ps.setString(3, pass);

            int rowsAffected = ps.executeUpdate();
            if(rowsAffected>0){
                System.out.println("registration Sucessfully");
            }else{
                System.out.println("registration Failed");
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }


    // login Method
    public String login() {

        sc.nextLine();

        // ---------------- EMAIL CHECK ----------------
        String email;

        while (true) {

            System.out.println("Enter Email");
            email = sc.nextLine();

            String emailQuery = "SELECT * FROM users WHERE email = ?";

            try {

                PreparedStatement ps = con.prepareStatement(emailQuery);
                ps.setString(1, email);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    // Email correct
                    break;
                } else {
                    System.out.println("Email not found!");
                    System.out.println("Please enter email again.");
                    System.out.println();
                }

            } catch (SQLException e) {

                System.out.println("Database Error: " + e.getMessage());
            }
        }


        // ---------------- PASSWORD CHECK ----------------

        while (true) {

            System.out.println("Enter Password");
            String pass = sc.nextLine();

            String passwordQuery =
                    "SELECT * FROM users WHERE email = ? AND password = ?";

            try {

                PreparedStatement ps = con.prepareStatement(passwordQuery);

                ps.setString(1, email);
                ps.setString(2, pass);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    return email;

                } else {

                    System.out.println("Incorrect Password!");
                    System.out.println("Please enter password again.");
                    System.out.println();
                }

            } catch (SQLException e) {

                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

        // user_exist Method
        public boolean users_exist (String email){
            String existQuery = "SELECT * FROM users WHERE email = ?";
            try {
                PreparedStatement ps = con.prepareStatement(existQuery);
                ps.setString(1, email);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return true;
                } else {
                    return false;
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            return false;
        }
    }
