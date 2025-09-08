package Map;

import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap <String,Integer> hMap= new HashMap<String,Integer>();
        hMap.put("Hitesh",27);
        hMap.put("Shubhash",35);
        hMap.put("Deepanshu",30);
        hMap.put("Monu",33);
        System.out.println(hMap);
        System.out.println(hMap.size());
        hMap.clear();
        System.out.println(hMap.isEmpty());
    }
}
