package CollectionsCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        // System.out.println("Hello World");

        int size = 10_000;
        List<Integer> nums = new ArrayList<>(size);

        Random r = new Random();
        for (int i = 0; i <= size; i++) {
            nums.add(r.nextInt(100));
        }

        // int result1 = nums.stream().map(n -> n*2).reduce(0, (c,e) -> c+e);
        long startTime = System.currentTimeMillis();
        int result1 = nums.stream().map(n -> {
            try {
                Thread.sleep(1);
            } catch (Exception e) {
                // e.printStackTrace();
            }
            return n * 2;
        }

        )
                .mapToInt(n -> n).sum();
        long endTime = System.currentTimeMillis();
        long duration1 = endTime - startTime;

        long startTime2 = System.currentTimeMillis();
        int result2 = nums.parallelStream().map(n -> {
            try {
                Thread.sleep(1);
            } catch (Exception e) {
                // e.printStackTrace();
            }
            return n * 2;
        })

                .mapToInt(n -> n).sum();
        long endTime2 = System.currentTimeMillis();
        long duration2 = endTime2 - startTime2;
        System.out.println(result1 + " Sequential Duration: " + duration1 + " ms");
        System.out.println(result2 + " Parallel Duration: " + duration2 + " ms");

    }
}
