package multithreading;

public class MTUsingSingleAccount {
    public static void main(String[] args)
    {
        BankAccount ac=new BankAccount();
        AcThread thread1=new AcThread("yumna",'w',1200,ac);
        AcThread thread2=new AcThread("jiya",'w',9000,ac);
        AcThread thread3=new AcThread("jenny",'w',100,ac);
        thread1.start();
        thread2.start();
        thread3.start();
        System.out.println("final account balance: "+ac.Amount);

    }

}
class BankAccount
{
    int Amount=10000;
    public void withdraw(int withdrawAmount,String Username)
    {
        if(Amount>=withdrawAmount)
        {
            Amount-=withdrawAmount;
            System.out.println(withdrawAmount+" amount withdrawed by "+Username);
            System.out.println(Amount+" is the balance");
        }
        else {
            System.out.println("there is no enough balance for "+Username);
        }
    }
    public void Deposit(int depositAmount,String Username)
    {
        System.out.println(Amount+" depostid by "+Username);
        Amount+=depositAmount;
        System.out.println(Amount+" is the balance");
    }
}

class AcThread extends Thread
{
    String name;
    BankAccount ac;
    char action;
    int Amount;
    AcThread(String name,char action,int Amount,BankAccount ac)
    {
        this.ac=ac;
        this.Amount=Amount;
        this.action=action;
        this.name=name;
    }
    public void run()
    {
        if(action=='d')
        {
            ac.Deposit(Amount,name);
        }
        else if(action=='w')
        {
            ac.withdraw(Amount,name);
        }
    }

}



