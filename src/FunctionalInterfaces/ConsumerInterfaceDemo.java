package FunctionalInterfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerInterfaceDemo {
    public static void usage(List<String> l,Consumer<String> c)
    {
        for(String name:l)
        {
            c.accept(name);
        }
    }


    public static void main(String[] args)
    {
        List<String> l=List.of("yumna","jenny","farm","thatha","Yusra");
        Consumer<String>  print=name-> System.out.print(name+" ");
        Consumer<String>  printLength=name-> System.out.print(name.length()+" ");
        Consumer<String>  printFirstLetter=name-> System.out.print(name.charAt(0)+" ");

        usage(l,print);
        System.out.println();
        usage(l,printLength);
        System.out.println();
        usage(l,printFirstLetter);


    }

}
