import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args)
    {
        NavigableSet<Integer> set=new TreeSet<>();
        set.add(23);
        set.add(15);
        set.add(90);
        set.add(85);
        set.add(32);
        set.add(11);
        set.add(9);
        System.out.println(set); //[9, 11, 15, 23, 32, 85, 90]
        System.out.println(set.floor(10)); //9
        System.out.println(set.ceiling(10)); //11

        //changes in subset also reflects in the original set
        SortedSet<Integer> sortedSubSet=set.subSet(11,85);
        sortedSubSet.add(45);
        System.out.println(sortedSubSet);  //[11, 15, 23, 32, 45]
        System.out.println(set); //[9, 11, 15, 23, 32, 45, 85, 90]


    }
}
