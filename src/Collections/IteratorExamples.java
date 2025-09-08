package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class IteratorExamples {
    public static void main(String[] args) {
        // Iterator will iterate only in forward direction
        // Addition and replacement not allowed of new element
        ArrayList al = new ArrayList<>();
        for(int a=0;a<=10;a++){
            al.add(a);
        }
        System.out.println(al);
//        Iterator il = al.iterator();;
        ListIterator il = al.listIterator();
        while(il.hasNext()){
            int i =(Integer) il.next();
            System.out.println(i);
//            if(i % 2 != 0){
//                il.remove();
//            }

            if(i%2==0){
                i++;
                il.set(i);
//                il.add(i);
            }
        }
        System.out.println(al);
    }
}
