package practice;

public class Armstrong {

	public static void main(String[] args) {
		int n=153;
		int temp=n;
		int rev;
		int sum=0;
		while(n>0) {
			rev=n%10;
			sum=sum+rev*rev*rev;
			n=n/10;
		}
		if(sum==temp) {
			System.out.println(temp+" is armstrong");
		}else {
			System.out.println(temp+" is not armstrong");
		}
	}

}
