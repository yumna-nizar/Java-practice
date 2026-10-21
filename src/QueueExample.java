import java.util.*;

public class QueueExample {
    public static void main(String args[])
    {
        Queue<Integer> q=new LinkedList<>();
        q.offer(15);
        q.offer(12);
        q.offer(13);
        q.offer(4);
        q.offer(178);
        q.offer(2);
        System.out.println(q);
        Iterator<Integer> lt=q.iterator();
        while(lt.hasNext())
        {
            System.out.println(lt.next());
        }
        Deque<Integer> d1=new LinkedList<>();
        Deque<Integer> d2=new ArrayDeque<>();




    }
}
