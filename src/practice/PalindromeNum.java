package practice;

public class PalindromeNum {

	public static void main(String[] args) {
		int n=121;
		int temp=n;
		int rev=0;
		while(n>0) {
			rev=rev*10+n%10;
			n=n/10;
		}
		if(temp==rev) {
			System.out.println(temp+" is palindrom");
		}else {
			System.out.println(temp+" is not palindrom");
		}
	}

}
