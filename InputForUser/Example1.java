import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Example1 {
    public  static void main(String a[]) throws IOException{
        // Using Buffer Reader the old version
        /** InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader bf = new BufferedReader(in);

        int num = Integer.parseInt(bf.readLine());
        System.out.println(num + 5);

        bf.close();**/

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        System.out.println(num + 6);

    }
}
