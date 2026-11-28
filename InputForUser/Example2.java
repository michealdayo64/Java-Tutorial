//package InputForUser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Example2 {
    public static void main(String a[]) throws NumberFormatException, IOException{

        BufferedReader bf = null;
        try{
            bf = new BufferedReader(new InputStreamReader(System.in));
            int num = Integer.parseInt(bf.readLine());
            System.out.println(num);
        }finally{
            bf.close();
        }
    }
}
