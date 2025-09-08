package List;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List a1 = new ArrayList();
        a1.add(0,24);
        a1.add(1,54);
        System.out.println(a1);

        List a2 = new ArrayList();
        a2.add(76);
        a2.add(95);
        a2.add(105);
        a2.add(120);
        a2.add(76);

        a1.addAll(2,a2);
        System.out.println(a1);

        System.out.println("5th Index value: "+a1.get(5));

        a1.set(5,150);
        System.out.println(a1);
        System.out.println("Index value of "+ a1.indexOf(150));
        System.out.println(a1.lastIndexOf(76));
        List a3 = new ArrayList();
        a3 = a1.subList(2,5);
        System.out.println(a3);
    }
}
