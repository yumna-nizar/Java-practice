package multithreading;

public class MTUsingRunnable {
    public static void main(String[] args)
    {
        Runnable r1=()->{
            for(int i=0;i<100;i++)
            {
                System.out.print("0 ");
            }
        };

        Thread thread=new Thread(r1);
        thread.start();
        for(int i=0;i<100;i++)
        {
            System.out.print("1 ");
        }

    }
    
}
