package practice;
import java.util.*;
public class SmallestNum {

	public static void main(String[] args) {
		int[]a= {9,7,6,10,5,4};
		int min=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}
		}System.out.println(min);

	}

}
