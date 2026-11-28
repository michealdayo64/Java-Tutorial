

// Throws Keyword exceptions

class A{
    public void show() throws ClassNotFoundException{
        Class.forName("ExceptionThrows");
    }

    public  void view() throws ClassNotFoundException{
        Class.forName("Demo");
    }
}




public class ExceptionThrows{
    public static void main(String a[]){
        System.out.println("Hello");
        A obj = new A();
        try{
            obj.view();
            System.out.print("Class Found");
            
        }catch (ClassNotFoundException e){
            System.out.println("Yea!! class not found " + e);
        }
    }
}