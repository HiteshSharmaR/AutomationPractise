package Set;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet s = new TreeSet();
        s.add(533);
        s.add(3);
        s.add(53);
        s.add(55);
        s.add(104);
        System.out.println(s);
        s.remove(53);
        System.out.println(s);
        System.out.println(s.headSet(53));
        System.out.println(s.tailSet(53));
    }
}
