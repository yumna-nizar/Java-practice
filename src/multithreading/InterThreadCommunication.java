package multithreading;


public class InterThreadCommunication {
    public static void main(String[] args)
    {
        Result r1=new Result();
        Thread teacher=new Thread(()->{
            r1.Teacher(23);
            r1.Teacher(42);
        });
        Thread student=new Thread(()->{
            r1.Student();
            r1.Student();
        });

        student.start();
        teacher.start();

    }
}

class Result {
    int marks;
    boolean isDeclared=false;

     synchronized void Teacher(int marks) {
        try {
            while(isDeclared)
            {
                wait();
            }
            System.out.println("updating marks...");
            Thread.sleep(5000);
            this.marks = marks;
            isDeclared=true;
            notify();

        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }


    }

     synchronized void Student() {

        try {
            while(!isDeclared)
            {
                wait();
            }
            System.out.println("checking marks...");
            Thread.sleep(1000);
            System.out.println("mark is: " + marks);
            isDeclared=false;
            notify();


        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

    }
}
