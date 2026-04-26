package FirstPracticePrograms;

import java.util.Scanner;

public class BinarySearch {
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
		
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr.length-i-1; j++) {
				if(arr[j]>arr[j+1]) {
					arr[j] = arr[j] + arr[j+1];
					arr[j+1] = arr[j] - arr[j+1];
					arr[j] = arr[j] - arr[j+1];
				}
			}
		}
		
		int start = 0, last = noOfEle - 1;
		int mid = (start+last)/2;
		boolean isNotFound = true;
		while(start <= last) {
			if(arr[mid]==noToFind) {
				System.out.println("Number Found!");
				isNotFound = false;
				break;
			} else if(noToFind < arr[mid]) {
				last = mid-1;
			} else {
				start = mid+1;
			}
			mid = (start+last)/2;
		}
		if(isNotFound) {
			System.out.println("Number Not Found!");
		}
		sc.close();
	}
}
