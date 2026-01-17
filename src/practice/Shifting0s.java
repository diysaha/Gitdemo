package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Shifting0s {

	public static void main(String[] args) {
		int[] a= {9,8,7,0,5,0,3,1,0};
		int n=a.length;
		int j=n-1;
		for(int i=n-1;i>=0;i--) {
			if(a[i]!=0) {
				a[j]=a[i];
				j--;
			}
		}			
			while(j>=0) {
				a[j]=0;
				j--;
			}
		System.out.println(Arrays.toString(a));		
	}
}
/*shifting to right
int[] a= {9,8,7,0,5,0,3,1,0};
int n=a.length;
int j=0;
for(int i=n-1;i>=0;i--) {
	if(a[i]!=0) {
		a[j]=a[i];
		j++;
	}
}
	
	while(j<=n-1) {
		a[j]=0;
		j++;
	}
System.out.println(Arrays.toString(a));
}
}*/

