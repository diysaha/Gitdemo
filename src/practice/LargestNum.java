package practice;

public class LargestNum {

	public static void main(String[] args) {
		int[]a= {9,7,6,10,5,4};
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}System.out.println(max);

	}

}
