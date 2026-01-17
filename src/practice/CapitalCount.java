package practice;

public class CapitalCount {
	public static void main(String[] args) {
		String input="MoUniKa";
		int count=0;
		for(int i=0;i<input.length();i++) {
			if(input.charAt(i)>='A'&& input.charAt(i)<='Z') {
				count++;
			}
		}
		System.out.println(count);
	}
}
