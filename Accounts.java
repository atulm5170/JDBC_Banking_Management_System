package JdbcProjects.BankingManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Accounts {
   private Connection connection;
   private Scanner scanner;

    public Accounts(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;

    }

    // open Account method
    public long open_account(String email){
        if(!account_exist(email)) {
            String openQuery = "INSERT INTO accounts(account_number, full_name, email, balance, security_pin) VALUES (?, ?, ?, ?, ?)";

            scanner.nextLine();
            System.out.println("Enter Full name");
            String fullName = scanner.nextLine();

            System.out.println("Enter Initial amount");
            double balance = scanner.nextDouble();

            scanner.nextLine();
            System.out.println("Enter Security pin");
            String security_pin = scanner.nextLine();

            try{
                long accountNumber = generateAccountNumber();
                PreparedStatement ps = connection.prepareStatement(openQuery);

                ps.setLong(1, accountNumber);
                ps.setString(2, fullName);
                ps.setString(3, email);
                ps.setDouble(4, balance);
                ps.setString(5, security_pin);

                int rowsAffected = ps.executeUpdate();
                if(rowsAffected>0){
                    return accountNumber;
                }else{
                    throw new RuntimeException("Account Creation Failed");
                }

            }catch(SQLException e){
                System.out.println(e.getMessage());
            }

        }
        throw new RuntimeException("Account Already Exist");

    }


    // get Account Number
    public long getAccountNumber(String email){
        String query = "SELECT account_number FROM accounts WHERE email = ?";
        try{
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getLong("account_number");

            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        throw new RuntimeException("Account number Does'nt Exist");
    }

    //generate Account Number Method
    public long generateAccountNumber(){
        try{
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery("SELECT account_number FROM accounts ORDER BY account_number DESC LIMIT 1");
            if(rs.next()){
                long last_account_number = rs.getLong("account_number");
                return last_account_number+1;

            }else{
                return 1000100;
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return 1000100;
    }

    // Exist Method
    public boolean account_exist(String email){
        String existQuery = "SELECT account_number FROM accounts WHERE email = ?";
        try{
            PreparedStatement ps = connection.prepareStatement(existQuery);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return true;
            }else{
                return false;
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }
}

