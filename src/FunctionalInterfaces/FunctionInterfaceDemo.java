package FunctionalInterfaces;

import java.util.function.Function;

public class FunctionInterfaceDemo {
    public static <T,R> R execute(Function<T,R> f, T input)
    {

        return f.apply(input);
    }

    public static void main(String args[])
    {
        Function<String,Integer> f1=name->name.length();
        Function<Integer,Integer> f2=length->length*length;


        System.out.println(execute(f1,"yumna"));
        System.out.println(execute(f2,5));



    }
}
