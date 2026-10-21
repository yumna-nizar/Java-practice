import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;

class Employee{
    String name;
    int age;
    Employee(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    public String toString()
    {
//        return "age"+age;
        return name;
    }


}
public class PriorityQueueDemo {
    public static void main(String[] args)
    {
        //Integer Priority Queue
        Queue<Integer> queue=new PriorityQueue<>();
        queue.add(3);
        queue.add(15);
        queue.add(23);
        queue.add(24);
        queue.add(16);
        queue.add(8);
        System.out.println(queue);
        while(!queue.isEmpty())
        {
            System.out.println(queue.poll());
        }

        //String Priority Queue
        Queue<String> queue2=new PriorityQueue<>();
        queue2.add("jenny");
        queue2.add("Reni");
        queue2.add("Pradeej");
        queue2.add("Abcd");
        System.out.println(queue2);
        while(!queue2.isEmpty())
        {
            System.out.println(queue2.poll());
        }

        //Custom Objects Priority Queue
//        Comparator<Employee> cp=(e1,e2)->Integer.compare(e1.age,e2.age);;
//        Queue<Employee> q1=new PriorityQueue<>((e1,e2)->e2.age-e1.age);
        Queue<Employee> q1=new PriorityQueue<>((e1,e2)->e1.name.compareTo(e2.name));
        q1.add(new Employee("Yumna",100));
        q1.add(new Employee("Zainab",20));
        q1.add(new Employee("Basura",21));
        q1.add(new Employee("reseheeda",23));
        q1.add(new Employee("nesrin",24));
        q1.add(new Employee("Aviansh",4));
        System.out.println(q1);

    }
}


