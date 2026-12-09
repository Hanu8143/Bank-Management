package bank;
import java.util.InputMismatchException;
import java.util.Scanner;
 import java.sql.Connection;
public class Main {
    public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     boolean cho=true;
     Bank bank=new Bank();
     Connection con = DBconnection.getConnection();
    
     while(cho){
        System.out.println("1.Create Account");
        System.out.println("2.Check Amount");
        System.out.println("3.Withdraw");
        System.out.println("4.Deposit");
        System.out.println("5.Exit");
        
        try{
        int choice =sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter Name:");
                String Name=sc.nextLine();
                
                System.out.println("Enter Amount");
                double Amount=sc.nextDouble();

                String Accountnumber=bank.generateAccnum();

                 Account account=new Account(Accountnumber,Name,Amount);
                 bank.addAccount(account);

                break;
            case 2:
                System.out.println("Enter Account Number:");
                String acnumber=sc.next();

                Account account2=bank.findAccount(acnumber);

                if(account2!=null){
                    System.out.println("Bank Balance:"+account2.getamount());
                }
                else{
                    System.out.println("Account not found");
                }

                break;
            case 3:
                System.out.println("Enter Account Number");
                String Acnumber =sc.next();

                 Account account3=bank.findAccount(Acnumber);

                 if(account3!=null){
                    System.out.println("Enter Amount:");
                    double amount=sc.nextDouble();
                    account3.withdraw(amount);
                 }
                 else{
                    System.out.println("Account not found:");
                 }

                break;

            case 4:
                 System.out.println("Enter Account Number");
                String Accnumber =sc.next();

                 Account account4=bank.findAccount(Accnumber);

                 if(account4!=null){
                    try{
                    System.out.println("Enter Amount");
                    double amount=sc.nextDouble();
                    account4.deposit(amount);
                 }
                 catch(InputMismatchException e){
                    System.out.println("Invalid input");
                 }
                }
                 else{
                    System.out.println("Account not found:");
                 }

                break;

                case 5:
                    String Acc=sc.next();
                    bank.removeAccount(Acc);
                    break;

            case 6:
                cho=false;
                break;
            default:
                System.out.println("Invalid Chioce");
        }
    }
    catch(InputMismatchException e){
        System.out.println("invalid input");
        sc.nextLine();
    }
}
        sc.close();
    }
}

