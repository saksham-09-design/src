package MyFiles;

public class BreakTest {
	public static void main(String args[]) {
		for(int i=1; i<=100; i++) {
			boolean isPrime = checkPrime(i);
			if(isPrime)
				System.out.println(i+" is a prime number");
		}
	}
	public static boolean checkPrime(int num) {
		boolean isPrime = true;
		if(num==1)
			return false;
		for(int i=2; i<(num/2)+1; i++) {
			if(num%i==0) {
				isPrime = false;
				break;
			}
		}
		return isPrime;
	}
}
