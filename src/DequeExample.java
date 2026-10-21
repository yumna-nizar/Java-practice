import java.util.ArrayDeque;
import java.util.Deque;

public class DequeExample {
    static void main() {
        //Deque used as Deque(double ended Queue)
        Deque<Integer> deque1=new ArrayDeque<>();
        deque1.add(23);
        deque1.addFirst(52);
        deque1.addLast(18);
        deque1.addFirst(73);
        System.out.println(deque1);
        deque1.remove();
        System.out.println(deque1);
        deque1.removeLast();
        System.out.println(deque1);

        //Deque used as Stack
        Deque<Integer> deque2=new ArrayDeque<>();
        deque2.push(23);
        deque2.push(54);
        deque2.push(67);
        deque2.push(12);
        System.out.println(deque2);
        deque2.pop();
        System.out.println(deque2);

    }
}
