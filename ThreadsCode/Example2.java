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

class Counter{
    int count;
    public synchronized void increment(){
        count++;
    }
}

public class Example2 {
    public static void main(String a[]) {

        Counter c = new Counter();

        Runnable obj1 = () -> {

            for (int i = 0; i <= 10000; i++) {
                //System.out.println("hi");

                c.increment();
                /**try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }**/
            }
        };
        Runnable obj2 = () -> {

            for (int i = 0; i <= 10000; i++) {
                c.increment();

                //System.out.println("hello");
                /** try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }**/
            }

        };

        // obj2.setPriority(Thread.MAX_PRIORITY);
        Thread tr1 = new Thread(obj1);
        Thread tr2 = new Thread(obj2);

        tr1.start();
        tr2.start();

        try {
            tr1.join();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        try {
            tr2.join();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        System.out.println(c.count);
    }
}
