package ExceptionHandeling;

public class SimpleTryCatchFinally {
	public static void main(String args[]) {
		int i_val = 0;
		try {
			for(int i=1; i<5; i++) {
				if(i==3) {
					i = 0;
				}
				i_val = i;
				System.out.println(30/i);
			}
		} catch(ArithmeticException ae) {
			System.out.println("Divide by Zero");
		} finally {
			System.out.println("Last I value is "+i_val);
		}
	}
}
