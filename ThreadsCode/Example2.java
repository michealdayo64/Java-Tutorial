package ThreadsCode;

/**
 * class A implements Runnable{
 * public void run(){
 * for(int i = 0; i < 100; i++){
 * System.out.println("hi");
 * try {
 * Thread.sleep(10);
 * } catch (InterruptedException e) {
 * // TODO Auto-generated catch block
 * e.printStackTrace();
 * }
 * }
 * }
 * }
 * 
 * class B implements Runnable{
 * public void run(){
 * for(int i = 0; i < 100; i++){
 * System.out.println("hello");
 * try {
 * Thread.sleep(10);
 * } catch (InterruptedException e) {
 * // TODO Auto-generated catch block
 * e.printStackTrace();
 * }
 * }
 * }
 * }
 **/

public class Example2 {
    public static void main(String a[]) {
        Runnable obj1 = () -> {

            for (int i = 0; i < 5; i++) {
                System.out.println("hi");

                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        };
        Runnable obj2 = () -> {

            for (int i = 0; i < 5; i++) {
                System.out.println("hello");
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }

        };

        // obj2.setPriority(Thread.MAX_PRIORITY);
        Thread tr1 = new Thread(obj1);
        Thread tr2 = new Thread(obj2);

        tr1.start();
        tr2.start();
    }
}
