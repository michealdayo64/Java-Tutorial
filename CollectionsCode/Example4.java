package CollectionsCode;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class Example4 {
    public static void main(String[] args) {
        //System.out.println("Hello World");

        List<Integer> nums = Arrays.asList(2,5,6,7);

        //Stream<Integer> s1 = nums.stream();
        //Stream<Integer> s2 = s1.filter(n -> n%2 == 0);
        //Stream<Integer> s3 = s2.map(n -> n * 2);
        //int s4 = s3.reduce(0, (a,b) -> a + b);

        /** 
        Predicate<Integer> pr = new Predicate<Integer>() {
            @Override
            public boolean test(Integer t) {
                return t%2==0;
            }
        };**/

        //Predicate<Integer> p = t -> t%2==0;

        int result = nums.stream().filter(t -> t%2==0).map(n -> n*2).reduce(0, (a,b) -> a + b);

        System.out.println(result);
    


        /**for(int i: nums){
            if(i%2==0){
                i = i * 2;
                num += i;
            }
        }
        System.out.println(num);**/

        //System.out.println(s4);
    }
}
