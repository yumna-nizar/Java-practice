package FunctionalInterfaces;

import java.util.function.Supplier;
import java.util.Random;

public class SupplierDemo {
    public static <T>void otpGenerator(Supplier<T> supplier,String msg)
    {
        System.out.print(supplier.get());
        System.out.println(msg);
    }


    public static void main(String[] args)
    {
        Random random=new Random();
        Supplier<Integer> OTPsupplier=()->
        {
           int otp= random.nextInt(100000, 999999);
            return otp;
        };

        Supplier<String> nameSupplier=()-> "john";


        otpGenerator(OTPsupplier," this otp is only valid for 10 mins");
        otpGenerator(nameSupplier," is the name of account holder");
    }

}
