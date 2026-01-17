package practice;

public class PrimeNum {

	public static void main(String[] args) {
		int n=11;
		int count=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count>1) {
			System.out.println(n+" is not prime");
		}else {
			System.out.println(n+" is prime");
		}
	}

}
