package FunctionalInterfaces;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

class Student
{
    String name;
    int marks;

     Student(String name,int marks)
    {
        this.name=name;
        this.marks=marks;
    }

}

public class ConsumerDemo2 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

//        Map<String,Integer> students=new TreeMap<>();
//        students.put("yumna",23);
//        students.put("yusra",76);
//        students.put("nasri",12);
//        students.put("mommu",85);
//        students.put("rasheeda",27);
//        students.put("nizar",50);
//        Consumer<String> cons=s-> System.out.println("name "+s+" result "+students.get(s));
//        for(String st:students.keySet())
//        {
//            cons.accept(st);
//        }


//        String name;
//        int marks;
//        List<Student> students=new ArrayList<>();
//        boolean choice=true;
//        int i=1;
//        while(choice==true)
//        {
//            System.out.println("enter the details of the student"+i++);
//            System.out.println("Enter name:");
//            name= sc.nextLine();
//            System.out.println("enter marks");
//            marks= sc.nextInt();
//            sc.nextLine();
//
//            students.add(new Student(name,marks));
//            System.out.println("do you want to add new student?(0/1)");
//           int option= sc.nextInt();
//           sc.nextLine();
//            if(option==1)
//            {
//                choice =true;
//            }
//            else {
//                choice =false;
//            }
//        }

        Consumer<Student> st=s-> System.out.println("name: "+s.name+" marks: "+s.marks);
        Consumer<Student> stundetname=s-> System.out.println(s.name);
        Consumer<Student> studentresults=s->{
            if(s.marks>60)
            {
                System.out.println("pass");
            }
            else {
                System.out.println("fail");
            }
        };

        Consumer studen=stundetname.andThen(studentresults);

        studen.accept(new Student("neha",90));

//        for(Student s:students)
//        {
//            st.accept(s);
//        }


    }

}
