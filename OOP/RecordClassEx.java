
record Aliens(int age, String name) {}

public class RecordClassEx {
    public static void main(String []args){

        Aliens alien1 = new Aliens(100, "Alien1");
        Aliens alien2 = new Aliens(100, "Alien1");

        System.out.println(alien1);
        System.out.println(alien2);
        System.out.println(alien1.equals(alien2));

    }
}
