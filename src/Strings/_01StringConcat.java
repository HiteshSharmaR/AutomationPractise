package Strings;

public class _01StringConcat {

    public static void main(String[] args) {
        String name1 = "Hitesh";
        String name2 = "Sharma";

        String name3 = "Hitesh Sharma";
        String name4 = "Hitesh Sharma";

        System.out.println(name1+name2);
        System.out.println(name1.equals(name2));
        System.out.println(name3==name4);
        System.out.println(name3.equals(name4));
        System.out.println(name1.concat(name2));
    }
}
