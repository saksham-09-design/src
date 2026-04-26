package FirstPracticePrograms;

import java.util.Scanner;

public class QuickSort {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number of Elements: ");
		int noOfEle = sc.nextInt();
		int arr[] = new int[noOfEle];
		System.out.println("Enter the Elements: ");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		sort_quick(arr, 0, arr.length-1);
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		sc.close();
	}
	public static void sort_quick(int arr[], int low, int high) {
		if(low<high) {
			int pivot = partition(arr, low, high);
			sort_quick(arr, low, pivot-1);
			sort_quick(arr, pivot+1, high);
		}
	}
	public static int partition(int arr[], int low, int high) {
		int pivot = arr[high];
		int i = low-1;
		for(int j=low; j<high; j++) {
			if(arr[j]<pivot) {
				i++;
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		i++;
		int temp = arr[i];
		arr[i] = arr[high];
		arr[high] = temp;
		return i;
	}
	
}
