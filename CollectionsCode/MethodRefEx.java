package CollectionsCode;

import java.util.Arrays;
import java.util.List;

public class MethodRefEx {
    public static void main(String[] args) {
        // System.out.println("Hello World");

        // Formal Method
        /** List<String> names = Arrays.asList("Dave", "Mark", "Left", "Josh");

        List<String> uNames = names.stream().map(name -> name.toUpperCase()).toList();
        System.out.println(uNames);**/

        List<String> names = Arrays.asList("Dave", "Mark", "Left", "Josh");

        List<String> uNames = names.stream().map(String::toUpperCase).toList();
        System.out.println(uNames);

        //uNames.forEach(n -> System.out.println(n));
        uNames.forEach(System.out::println);

    }
}
