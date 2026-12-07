package CollectionsCode;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalEx {
    public static void main(String[] args) {
        // System.out.println("Hello World");

        List<String> names = Arrays.asList("Dave", "Mark", "Left", "Josh");

        //Optional<String> name = names.stream().filter(n -> n.contains("f")).findFirst();
        //System.out.println(name.orElse("Name not found"));

        String name = names.stream().filter(n -> n.contains("f")).findFirst().orElse("not Found");
        System.out.println(name);
    }
}
