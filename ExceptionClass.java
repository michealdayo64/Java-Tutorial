
// Creating your own exception
class Myexception extends Exception {
	public Myexception(String msg) {
		super(msg);
	}
}

public class ExceptionClass {
	public static void main(String a[]) {
		int i = 20;
		int j = 0;

		try {
			j = 18 / i;
			// This is for throw keyworld
			if (j == 0) {
				throw new Myexception("I don't want to print zero");
			}
		} catch (Myexception e) {
			j = 18 / 1;
			System.out.println("This is default data " + e);

		} catch (ArithmeticException e) {
			System.out.println("This is for arithmentic exception");
		} catch (Exception e) {
			System.out.println("Again Something went wrong");
		}

		System.out.println(i);
	}
}