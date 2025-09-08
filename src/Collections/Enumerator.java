package Collections;

import java.util.Enumeration;
import java.util.Vector;

public class Enumerator {
// Application for Vector and HashTable
    public static void main(String[] args) {
        Vector v = new Vector<>();
        for (int a =0; a<=10;a++){
            v.addElement(a);
        }
        System.out.println(v);

        Enumeration e = v.elements();
        while(e.hasMoreElements()){
            int b = (Integer) e.nextElement();
            System.out.println(b+"");
        }
        }
}
