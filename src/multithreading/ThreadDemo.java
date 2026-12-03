package multithreading;

public class ThreadDemo {
    public static void main(String[] args)
    {
        Thread MyThread=Thread.currentThread();
        System.out.println("Name of Current thread : "+MyThread.getName());
        System.out.println("Id Of Current Thread : "+MyThread.threadId());
        System.out.println("Is this a Deamon thread : "+MyThread.isDaemon());
        System.out.println("Is this Thread Alive : "+MyThread.isAlive());
        System.out.println("State of the Thread : "+MyThread.getState());
    }

}
