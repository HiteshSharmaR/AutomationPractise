package Set;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

    public static void main(String[] args) {

        HashSet test = new HashSet();
        test.add("Hitesh");
        test.add("Sharma");
        test.add("Vertex");
        test.add("QA");
        System.out.println(test);
        test.remove("Vertex");
        System.out.println(test);
        Iterator e = test.iterator(); {
            while(e.hasNext()){
                System.out.println(e.next());
            }
        }
        test.clear();
        System.out.println("HashSet is cleared : "+test);
    }
}
