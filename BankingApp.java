package JdbcProjects.BankingManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;


public class BankingApp {

        private static final String url = "jdbc:mysql://localhost:3306/banking_system";
        private static final String user = "root";
        private static final String pass = "YOUR_MYSQL_PASSWORD";

        public static void main(String[] args) throws ClassNotFoundException, SQLException {

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection connection = DriverManager.getConnection(url, user, pass);

                Scanner scanner = new Scanner(System.in);

                // classes Objects
                Users users = new Users(connection, scanner);
                Accounts accounts = new Accounts(connection, scanner);
                AccountManager accountManager = new AccountManager(connection, scanner);

                String email;
                long account_number;

                while(true){
                    System.out.println("==================Welcome To Banking Management System==============");
                    System.out.println();
                    System.out.println("1. Register");
                    System.out.println("2. login");
                    System.out.println("3. Exit");

                    System.out.println("Enter Your Choice");
                    int choice1 = scanner.nextInt();

                    switch (choice1){
                        case 1 :
                            users.register();
                            break;

                        case 2 :
                            email = users.login();
                            if(email!=null){
                                System.out.println();
                                System.out.println("User Logged In");

                                if(!accounts.account_exist(email)){
                                    System.out.println();
                                    System.out.println("1. Open A new Bank Account");
                                    System.out.println("2. Exit");

                                    if(scanner.nextInt()==1){
                                        account_number = accounts.open_account(email);
                                        System.out.println("Accounte Created Sucessfully");
                                        System.out.println("Your Account Number is : " + account_number);
                                    }else{
                                        break;
                                    }
                                }

                                account_number = accounts.getAccountNumber(email);
                                int choice2 =0;
                                while(choice2!=5){
                                    System.out.println();
                                    System.out.println("1. debit Money");
                                    System.out.println("2. credit money");
                                    System.out.println("3. Transfer Money");
                                    System.out.println("4. check Balance");
                                    System.out.println("5. Log Out");

                                    System.out.println("Enter your Choice");
                                    choice2 = scanner.nextInt();

                                    switch (choice2){

                                        case 1 :
                                            accountManager.debit_money(account_number);
                                            break;

                                        case 2:
                                            accountManager.credit_Money(account_number);
                                            break;

                                        case 3 :
                                            accountManager.transferMoney(account_number);
                                            break;

                                        case 4:
                                            accountManager.getBalance(account_number);
                                            break;

                                        case 5:
                                            break;

                                        default:
                                            System.out.println("Invalid Choice! re-Enter");
                                            break;
                                    }
                                }
                            }
                            else{
                                System.out.println("incorrect email or password");
                            }

                            case 3:
                            System.out.println("Thank you For Using Banking System");
                            System.out.println("Exitting System");
                            return;
                        default:
                            System.out.println("Enter Valid Choice");
                    }
                }

            }catch (ClassNotFoundException | SQLException e){
                System.out.println(e.getMessage());
            }

        }
    }
