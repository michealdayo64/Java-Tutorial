package CollectionsCode;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class Example2 {
    public static void main(String a[]){
        // HashMap
        //Map<String, Integer> studs = new HashMap<>();
        // Hashtable works with synchronize for Threads
        Map<String, Integer> studs = new Hashtable<>();

        studs.put("Mike", 44);
        studs.put("Dave", 78);
        studs.put("Doyin", 28);
        studs.put("Mark", 28);

        //System.out.println(studs.get("Mike"));

        System.out.println(studs.keySet());

        for(String s: studs.keySet()){
            System.out.println(s + ":" + studs.get(s));
        }
    }
}
