import java.util.HashSet;

class Student{
    int age;
    String name;

    Student(String name,int age)
    {
        this.name=name;
        this.age=age;
    }
    public String toString()
    {
        return name+" "+age;
    }

    @Override
    public int hashCode() {
        return name.length() + age;
    }

    @Override
    public boolean equals(Object st)
    {
        Student s=(Student)st;
       return name.equals(s.name) && age==s.age;
    }





}
public class HashCodeDemo {
    public static void main(String[] args)
    {
        System.out.println("Anu".hashCode());
        System.out.println("Bob".hashCode());
        Student s1=new Student("Bob",18);
        Student s2=new Student("Anu",18);
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        HashSet<Student> students=new HashSet<>();
        students.add(new Student("Anu",21));
        students.add(new Student("Anu",21   ));

        System.out.println(students);


    }

}
