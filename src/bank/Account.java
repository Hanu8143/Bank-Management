package bank;

public class Account {
    public  String Accountnumber;
    public String Name;
    private double Amount;
    public Account(String Accountnumber,String Name,double Amount){
       this.Accountnumber=Accountnumber;
       this.Name=Name;
       this.Amount=Amount;
    }
    public  void deposit(double amount){
        Amount=Amount+amount;
        System.out.println("Deposit successful");
        System.out.println("Current Balance: "+Amount);
    }
    public void withdraw(double amount){
        if(Amount<amount){
            System.out.println("Insufficient balance");
        }
        else{
            Amount-=amount;
            System.out.println("Amount withdraw is successful");
        }
    }
    public String GetAccountnumber(){
        return Accountnumber;
    }

    public double getamount(){
        return Amount;
    }

}
