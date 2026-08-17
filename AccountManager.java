package JdbcProjects.BankingManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountManager {

    private Connection connection;
    private Scanner scanner;

    public AccountManager(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;

    }

    // debit money Method
    public void debit_money(long account_number)throws SQLException {
        System.out.println("Enter Amount");
        double amount = scanner.nextDouble();

        scanner.nextLine();
        System.out.println("Enter Security Pin");
        String securityPin = scanner.nextLine();

        try{
            connection.setAutoCommit(false);
            String query = "SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?";
            if(account_number!=0){
                PreparedStatement ps = connection.prepareStatement(query);

                ps.setLong(1, account_number);
                ps.setString(2, securityPin);
                ResultSet rs = ps.executeQuery();

                if(rs.next()){
                    double current_balance = rs.getDouble("balance");

                    if(amount<current_balance){
                        String debit_Query = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
                        PreparedStatement debitPst = connection.prepareStatement(debit_Query);

                        debitPst.setDouble(1, amount);
                        debitPst.setLong(2, account_number);

                       int rowsAffected = debitPst.executeUpdate();
                       if(rowsAffected>0){
                           System.out.println("Rs. " + amount + " is debited sucessfully");
                           connection.commit();
                           connection.setAutoCommit(true);
                           return ;
                       }else{
                           System.out.println("Tranjection Failed");
                           connection.rollback();
                           connection.setAutoCommit(true);
                       }
                    }else{
                        System.out.println("Insufficient balance");
                    }
                }else{
                    System.out.println("invalid Pin");
                }
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        connection.setAutoCommit(true);
    }


    // credit money Method
    public void credit_Money(long account_number)throws SQLException{
        System.out.println("Enter Amount");
        double amount = scanner.nextDouble();

        scanner.nextLine();
        System.out.println("Enter Security pin");
        String security_pin = scanner.nextLine();

        try{
            connection.setAutoCommit(false);
            String query = "SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?";
            if(account_number!=0) {
                PreparedStatement ps = connection.prepareStatement(query);

                ps.setDouble(1, account_number);
                ps.setString(2, security_pin);

                ResultSet rs  = ps.executeQuery();

                if (rs.next()) {
                    String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

                    PreparedStatement creditPst = connection.prepareStatement(creditQuery);
                    creditPst.setDouble(1, amount);
                    creditPst.setLong(2, account_number);

                    int rowsAffected = creditPst.executeUpdate();
                    if (rowsAffected > 0) {
                        System.out.println("Rs " + amount + " credited sucessfully");
                        connection.commit();
                        connection.setAutoCommit(true);
                        return;
                    }else{
                        System.out.println("Tranjection failed");
                        connection.rollback();
                        connection.setAutoCommit(true);
                    }
                }else{
                    System.out.println("Invalid Pin");
                }
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }


       // transfer amount
public void transferMoney(long sender_account_number)throws SQLException{
    System.out.println("Enter Reciver Account Number");
    long receiver_account_number = scanner.nextLong();

    System.out.println("Enter amount to Send");
    double amount = scanner.nextDouble();

    scanner.nextLine();
    System.out.println("Enter Security Pin");
    String securityPin = scanner.nextLine();

    connection.setAutoCommit(false);
    if(sender_account_number!=0 && receiver_account_number!=0){

        String query = "SELECT * FROM accounts WHERE account_number = ? AND security_pin = ?";
        PreparedStatement ps = connection.prepareStatement(query);

        ps.setLong(1, sender_account_number);
        ps.setString(2, securityPin);

       ResultSet rs = ps.executeQuery();

       if(rs.next()){
           double current_balance = rs.getDouble("balance");

           if(amount<current_balance){
               String debit_query = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
               String credit_query = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

               PreparedStatement debitPs = connection.prepareStatement(debit_query);
               debitPs.setDouble(1, amount);
               debitPs.setLong(2, sender_account_number);
              int rowsAffected1 = debitPs.executeUpdate();

               PreparedStatement creditPs = connection.prepareStatement(credit_query);
               creditPs.setDouble(1, amount);
               creditPs.setLong(2, receiver_account_number);
               int rowsAffected2 = creditPs.executeUpdate();

               if(rowsAffected1>0 && rowsAffected2>0){
                   System.out.println("tranjection Sucessfully");
                   System.out.println("Rs " + amount + " transfered Sucessfully");
                   connection.commit();
                   connection.setAutoCommit(true);
                   return;
               }else{
                   System.out.println("Tranjection failed");
               }
           }else{
               System.out.println("insufficient Balance");
           }
       }else{
           System.out.println("Invalid Security pin");
       }
    }else{
        System.out.println("Invalid Account Number");
    }

}

    // get Balance Method
    public void getBalance(long account_number)throws SQLException{
        scanner.nextLine();
        System.out.println("Enter Security Pin");
        String securityPin = scanner.nextLine();

        String query = "SELECT balance FROM accounts WHERE account_number = ? AND security_pin = ?";
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setLong(1, account_number);
        ps.setString(2, securityPin);
        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            double balance = rs.getDouble("balance");
            System.out.println("Balance : " + balance);
        }else{
            System.out.println("Invalid Pin");
        }
    }

}
