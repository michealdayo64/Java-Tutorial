package CollectionsCode;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Example1 {
    public static void main(String a[]){
        // Here you can get individual and index number, hence use List
       /** Collection<Integer> nums = new ArrayList<Integer>();
        nums.add(3);
        nums.add(7);
        nums.add(8);
        nums.add(5);**/

        // List
        /** List<Integer> nums = new ArrayList<Integer>();
        nums.add(3);
        nums.add(7);
        nums.add(8);
        nums.add(5);     
        
        System.out.println(nums.get(3));

        for(int n: nums){
            System.out.println(n);
        }**/

        // Set with Hashset
        /** Set<Integer> nums = new HashSet<Integer>();
        nums.add(3);
        nums.add(7);
        nums.add(8);
        nums.add(5);     
        
        //System.out.println(nums.get(3));

        for(int n: nums){
            System.out.println(n);
        }**/

        // Set with TreeSet
        Set<Integer> nums = new TreeSet<Integer>();
        nums.add(32);
        nums.add(75);
        nums.add(84);
        nums.add(59);     
        
        //System.out.println(nums.get(3));

        for(int n: nums){
            System.out.println(n);
        }

        
    }
}
