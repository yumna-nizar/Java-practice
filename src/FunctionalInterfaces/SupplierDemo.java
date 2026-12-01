package FunctionalInterfaces;

import java.util.function.Supplier;
import java.util.Random;

public class SupplierDemo {
    public static void otpGenerator(Supplier<String> supplier,String msg)
    {
        System.out.println(supplier.get());
        System.out.println(msg);
    }


    public static void main(String[] args)
    {
        Random random=new Random();
        Supplier<String> OTPsupplier=()->
        {
           int otp= random.nextInt(100000, 999999);
            return String.valueOf(otp);
        };

        otpGenerator(OTPsupplier,"this otp is only valid for 10 mins");
        otpGenerator(OTPsupplier,"this otp is only valid for 5 mins");
    }

}
