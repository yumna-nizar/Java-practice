package multithreading;

class TicketCounter
{
    int availableTickets=1;
    public void BookTickets(String Username)
    {
        System.out.println(Username+" is checking for available tickets");
        if(availableTickets>0)
        {
            System.out.println(Username+" booked tickets");
            availableTickets--;
        }
        else {
            System.out.println(Username+" found No Tickets");
        }

    }


}
class My_Thread extends Thread
{
    String Username;
    TicketCounter counter;
    My_Thread(String Username,TicketCounter counter)
    {
        this.Username=Username;
        this.counter=counter;
    }

    public void run()
    {
        counter.BookTickets(Username);
    }

}
public class TicketBooking {
    public static void main(String[] args)
    {
        TicketCounter counter=new TicketCounter();
        My_Thread thread1=new My_Thread("Yumna",counter);
        My_Thread thread2=new My_Thread("Jiya",counter);
        My_Thread thread3=new My_Thread("Jenny",counter);
        thread1.start();
        thread2.start();
        thread3.start();
    }
}
