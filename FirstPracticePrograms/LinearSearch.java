package FirstPracticePrograms;
import java.util.Scanner;
public class LinearSearch {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number of Elements: ");
		int noOfEle = sc.nextInt();
		int arr[] = new int[noOfEle];
		System.out.println("Enter the Elements: ");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.print("Enter the Element to Search: ");
		int noToFind = sc.nextInt();
		boolean isNotFound = true;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]==noToFind) {
				System.out.println("Number Found at "+(i+1));
				isNotFound = false;
				break;
			}
		}
		if(isNotFound) {
			System.out.println("Number not Foud!");
		}
		sc.close();
	}
}
