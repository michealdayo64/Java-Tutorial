package CollectionsCode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student{
    int age;
    String name;

    @Override
    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }

    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }



    
}

public class Example3 {
    public static void main(String a[]){

        Comparator<Student> com = new Comparator<Student>() {
            
            public int compare(Student i, Student j){
                if(i.age > j.age){
                    return 1;
                }else{
                    return -1;
                }
            }
        };

        List<Student> nums = new ArrayList<>();
        nums.add(new Student(34, "Dave"));
        nums.add(new Student(88, "Mark"));
        nums.add(new Student(95, "Left"));
        nums.add(new Student(23, "Josh"));

        // Sort
        Collections.sort(nums, com);

        for(Student st : nums){
            System.out.println(st);
        }
        
    }

@Override
public String toString() {
    return "Student []";
}
}
