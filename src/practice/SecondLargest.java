package practice;

import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		
		int[]a= {9,8,5,6,3,10,11};
		int firstlargest;
		int secondlargest;
		if(a[0]>a[1]) {
			firstlargest=a[0];
			secondlargest=a[1];
		}else {
			firstlargest=a[1];
			secondlargest=a[0];
		}
		for(int i=2;i<a.length;i++) {
			if(a[i]>firstlargest) {
				secondlargest=firstlargest;
				firstlargest=a[i];
			}else if(a[i]>secondlargest&& a[i]!=firstlargest) {
				secondlargest=a[i];
			}
		}
		System.out.println(secondlargest);
	}
}
// for second smallest
		/*int[]a= {9,8,5,6,3,10,11};
		int firstsmallest;
		int secondsmallest;
		if(a[0]<a[1]) {
			firstsmallest=a[0];
			secondsmallest=a[1];			
		}else {
			firstsmallest=a[1];
			secondsmallest=a[1];
		}
		for(int i=2;i<a.length;i++) {
			if(a[i]<firstsmallest) {
				secondsmallest=firstsmallest;
				firstsmallest=a[i];
				
			}else if(a[i]<secondsmallest && a[i]!=firstsmallest) {
				secondsmallest=a[i];
			}
		}
		System.out.println(secondsmallest);
	}
}*/