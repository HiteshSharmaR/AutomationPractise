package Set;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Exercise {
        private LinkedHashSet <String> h;
        private TreeSet <String>t;

        public Exercise(){
            h =new LinkedHashSet<>();
            t = new TreeSet<>();
    }
    public void addStudent(String name){
            h.add(name);
            t.add(name);
    }
    public void removeStudent(String name){
            h.remove(name);
            t.remove(name);
    }
    public boolean checkStudent(String name){
           return t.contains(name);
    }
    public void displayStudentsOrderAdded(){
            System.out.println(h);
    }
    public void displayStudentsAlphabetically(){
            System.out.println(t);
    }
    public static void main(String[] args) {
            Exercise ex = new Exercise();
            ex.addStudent("Hitesh");
            ex.addStudent("Mahesh");
            ex.addStudent("Gaurav");
            ex.removeStudent("Gaurav");
            System.out.println("Is Hitesh in the collection? " + ex.checkStudent("Hitesh"));
            ex.displayStudentsOrderAdded();
            ex.displayStudentsAlphabetically();
    }
}
