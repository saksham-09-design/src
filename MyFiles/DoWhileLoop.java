package MyFiles;

public class DoWhileLoop {
	public static void main(String args[]) {
		int a = 0, b = 1, n = 10;
		int c = 0;
		System.out.print(a+" "+b);
		n -= 2;
		do {
			c = a+b;
			System.out.print(" "+c);
			a = b;
			b = c;
			n--;
		} while(n>0);
	}
}
