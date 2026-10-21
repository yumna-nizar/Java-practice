package collection.types;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class CollectionLinkedLIst {
    public static void main(String[] args)
    {
        LinkedList<Integer> newlist=new LinkedList<>(List.of(23,45,67,12,21,32));
       ListIterator<Integer> Itr1=newlist.listIterator();

       //rversing a list without the descendingIterator method
        while(Itr1.hasNext())
        {
            Itr1.next();
            if(!Itr1.hasNext())
            {
                while(Itr1.hasPrevious())
                {
                    System.out.println(Itr1.previous());
                }
                break;
            }
        }


        //reversing the list with descendingIterator method
        Iterator<Integer> lsititr= newlist.descendingIterator();

    }


}
