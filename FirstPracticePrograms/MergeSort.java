package FirstPracticePrograms;

import java.util.Scanner;

public class MergeSort {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number of Elements: ");
		int noOfEle = sc.nextInt();
		int arr[] = new int[noOfEle];
		System.out.println("Enter the Elements: ");
		for(int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		sort_merge(arr, 0, arr.length-1);
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		sc.close();
	}
	public static void sort_merge(int arr[], int low, int high) {
		if(low>=high) {
			return;
		}
		int mid = (high+low)/2;
		sort_merge(arr, low, mid);
		sort_merge(arr, mid+1,high);
		merge(arr, low, mid, high);
	}
	public static void merge(int arr[], int low, int mid, int high) {
		int merged[] = new int[high-low+1];
		int idx1 = low, idx2 = mid+1, i=0;
		
		while(idx1<=mid && idx2<=high) {
			if(arr[idx1]<arr[idx2]) {
				merged[i++] = arr[idx1++];
			} else {
				merged[i++] = arr[idx2++];
			}
		}
		while(idx1<=mid) {
			merged[i++] = arr[idx1++];
		}
		while(idx2<=high) {
			merged[i++] = arr[idx2++];
		}
		
		for(int x=0, j=low; x<merged.length; j++, x++) {
			arr[j] = merged[x];
		}
	}
}
