
import javax.lang.model.util.*;

public class Account {

    private int accountno;
    private String name;
    private String address;
    private  int phno;
    private int dob;
    protected double balance;

    Account(int accountno,String name,String address,int phno,int dob,double balance){

        this.accountno=accountno;
        this.name=name;
        this.address=address;
        this.phno=phno;
        this.dob=dob;
        this.balance=balance;

    }
    void closeaccount(){
        System.out.println("close the account"+name+accountno);
    }
void showbalance(){
    System.out.println("your account balance is "+balance);
}
class SavingsAccount extends Account{ //im m extending the class from account
    SavingsAccount(int accountno,String name,String address,int phno,int dob){
        super(accountno,name,address,phno,dob,balance);
    }
public void fixeddeposit(double amount){
    if(amount<=balance){
     balance=balance-amount;
    
    System.out.println("fixed deposit :"+amount);
    }
    else {
        System.out.println("you dont have that balance:"+amount);
    }
    }
public void liquidate (double amount){
    balance+=amount;
    System.out.println("your liquidate is:");
}
}

}
class LoanAccount extends Account{
     LoanAccount(int accountno,String name,String address,int phno,int dob,double balance){
        super(accountno,name,address,phno,dob,balance);

    }

    public void payEMI(double amount){

        balance -= amount;
            System.out.println("your emi amount is:"+ amount);

        }

        
        public  void topUpLoan(double amount){
            balance += amount;
                System.out.println("yes you can afford tpuploan:"+ amount);
            }
        }
    class Maintest{

    

    public static void main(String[] args) {
      SavingsAccount sa = new SavingsAccount(10938,"shubham panjiyara","tangra",6290754634,15000);
        sa.showbalance();
        sa.fixeddeposit(4556);
        sa.liquidate(4666);

        LoanAccount la=new LoanAccount(
            2097877,"monu","secterv",629145193,16000);
            la.payemi(3000);
            la.topuploan(6888);
            la.showbalance();

      }
        
    }

