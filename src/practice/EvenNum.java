package practice;

public class EvenNum {

	public static void main(String[] args) {
		int[]a= {9,8,7,6,4,5};
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				System.out.println(a[i]);	
			}
		}
		
	}

}
/*for odd numbers
for(int i=0;i<a.length;i++) {
if(a[i]%2!=0) {
	System.out.println(a[i]);*/