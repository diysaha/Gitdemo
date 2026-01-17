package practice;

import java.util.Arrays;

public class BinarySearch {

	public static void main(String[] args) {
		int[] a= {5,6,7,8,9};
		int n=8;
		int result=binarySearch(a,n);
		if(result== -1) {
			System.out.println("element is not present");
		}else {
			System.out.println("element is present at: "+result);
		}
	}
	
	public static int binarySearch(int[]a, int n) {
		int left=0;
		int right=a.length-1;
		while(left<=right) {
			int mid=left+(right-left)/2;
			if(a[mid]==n) {
				return mid;
			}
			if(a[mid]<n) {
				left=mid+1;
			}else {
				right=mid-1;
			}
		}
		
			
		return -1;
	}

}
