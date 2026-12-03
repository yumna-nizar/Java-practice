package multithreading;


public class MTUsingThreadClass {

    public static void main(String[] args)
    {
        Mythread thread1=new Mythread();
        thread1.start();
        for(int i=0;i<100;i++)
        {
            System.out.print("0 ");
        }

    }

}
class Mythread extends Thread {
    public void run()
    {
        for(int i=0;i<100;i++)
        {
            System.out.print("1 ");
        }
    }

}

