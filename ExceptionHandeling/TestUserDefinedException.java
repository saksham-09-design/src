package ExceptionHandeling;
import java.util.Scanner;
public class TestUserDefinedException {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number of Orders: ");
		int NoOfOrders = sc.nextInt();
		try {
			if(NoOfOrders > 3) {
				throw new OrderLimitException();
			} else {
				System.out.println("Congrats! your order has been placed.");
			}
		} catch(OrderLimitException ole) {
			System.out.println("System Raised an Exception: ");
			System.out.println(ole.getMessage());
		} finally {
			sc.close();
		}
	}
}
