//package InputForUser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Example2 {
    public static void main(String a[]) throws NumberFormatException, IOException{
        // With finally to close Buffer Reader
        /**BufferedReader bf = null;
        try{
            bf = new BufferedReader(new InputStreamReader(System.in));
            int num = Integer.parseInt(bf.readLine());
            System.out.println(num);
        }finally{
            bf.close();
        }**/

        // Wthout finally to close Buffer Reader
        int num = 0;
        try(BufferedReader bf = new BufferedReader(new InputStreamReader(System.in))){
            num = Integer.parseInt(bf.readLine());
            System.out.println(num);
        }
            
        }
    }


