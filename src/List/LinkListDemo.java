package List;

import java.util.LinkedList;

public class LinkListDemo {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.add("Hitesh");
        list.add("Sharma");
        list.add(23000);

        System.out.println(list);

        list.addFirst("Added First");
        list.addLast("Added Last");

        System.out.println(list);
    }
}
