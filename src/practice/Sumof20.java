package practice;


public class Sumof20 {

	public static void main(String[] args) {
		int[] a= {4,17,5,6,3,9,8,12,11,16};
		int target=20;
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]+a[j]==target) {
					System.out.println(a[i]+","+a[j]);
				}
			}
		}

	}

}
