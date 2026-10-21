package collection.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class CollectionTypes1 {
    static void main() {
        ArrayList<Integer> abc=new ArrayList<>();
//        abc.iterator();
//        ArrayList list=new ArrayList();
//        list.add(100);
//        list.add("java");
//        list.add(2.4);
//        String st=(String) list.get(0);
//        ArrayList<Integer> list1=new ArrayList<>();
//        ArrayList<Integer> list2=new ArrayList<>();
//        list1.add(10);
//        list1.add(700);
//        list1.add(80);
//        list1.add(92);
//        System.out.println(list1);
//       list2.add(43);
//       list2.add(89);
//       list2.add(54);
//        System.out.println("list 2= "+list2);
//        list2.addAll(list1);
//        list2.remove(Integer.valueOf(43));
//        System.out.println(list2);
//        List<Integer> list3=List.of(2,3,1,6);
//        list2.addAll(list3);
//        System.out.println(list2);
//        List<Integer> list4=new ArrayList<>(List.of(5,3,8,7));
//        System.out.println("list 4= "+list4);
//        list4.add(30);
//        System.out.println(list4);
        ArrayList<String> list5=new ArrayList<>(List.of("a","b","c","d","e"));
        ListIterator<String> it=list5.listIterator();

        it.next();
        it.next();
        it.set("m");
        System.out.println(list5);
        it.add("k");
        System.out.println(list5);
        it.set("j");
        System.out.println(list5 );
//       while(it.hasPrevious())
//       {
//           String s=it.next();
//           System.out.println(s);
//       }
        System.out.println(list5);
        
//
//        System.out.println(list5);
//        for(String str:list5)
//        {
//            if(str=="d")
//            {
//             list5.remove(str);
//            }
//        }
//        System.out.println(list5);
//        Iterator<String> itr=list5.iterator();
//        while(itr.hasNext())
//        {
//            String st=itr.next();
//            if(st=="b")
//            {
//                itr.remove();
//            }
//        }
//        System.out.println(list5);


    }
}
