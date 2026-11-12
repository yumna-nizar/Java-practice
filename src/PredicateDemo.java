import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemo {
    public static void filteringString(List<String> names,Predicate p)
    {
        ArrayList result=new ArrayList();
        for(String name:names)
        {
           if(p.test(name))
           {
               result.add(name);
           }
        }
        System.out.println(result);

    }

    public static void main(String[] args)
    {

//        Predicate<Integer> intpr=(i)-> i>10;
//        System.out.println(intpr.test(11));
       List<String>  names= List.of("diya","yumna","jiya","amna","reni","jambakka","fidha","thasfiya","jenny");
       Predicate<String> haveGreaterThan5=(name)-> name.length() > 5;
       Predicate<String> isFirst_J=(name)->name.charAt(0)=='j';

       filteringString(names,isFirst_J);
       filteringString(names,haveGreaterThan5);
       filteringString(names,isFirst_J.and(haveGreaterThan5));








    }

}
