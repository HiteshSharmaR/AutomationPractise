package Strings;

public class _02StringBuffer {

    public static void main(String[] args) {
        StringBuffer name = new StringBuffer();
//        name.append("Hitesh Sharma");
        name.insert(13, 'a');
        System.out.println(name);
    }
}
