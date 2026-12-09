package bank;
import java.util.ArrayList;
public class Bank {
    private ArrayList<Account> accounts;
    private static int nextAccountNumber=1001;
    public Bank(){
        accounts=new ArrayList<>();
    }
    public String generateAccnum(){
        return String.valueOf(nextAccountNumber++);
    }
    public void addAccount(Account account){
        accounts.add(account);
    }
    public Account findAccount(String AccNo){
        for(Account accout:accounts){
            if(accout.GetAccountnumber().equals(AccNo)){
                return accout;
            }
        }
        return null;
    }
    public void removeAccount(String AccNo){
        Account acc=findAccount(AccNo);
        if(acc!=null){
            accounts.remove(acc);
            System.out.println("Your Account is removed:");
          }
          else{
            System.out.println("Account not found");
          }
        }
    }

