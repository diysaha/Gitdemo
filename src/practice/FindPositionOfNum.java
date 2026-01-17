package practice;

public class FindPositionOfNum {

	public static void main(String[] args) {
		int[]a= {9,8,5,6,4,3};
		int n=3;
		for(int i=0;i<a.length;i++) {
			if(a[i]==n) {
				System.out.println(i);
			}
		}
	}

}
