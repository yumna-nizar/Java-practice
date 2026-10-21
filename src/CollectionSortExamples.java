import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CollectionSortExamples {
    public static void main(String[] args)

    {
        List<Integer> list1=new ArrayList<>(List.of(56,34,78,12,90,23));
        Collections.sort(list1);
        System.out.println(list1);


    }

}
