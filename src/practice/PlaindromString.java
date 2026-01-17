package practice;

public class PlaindromString {

	public static void main(String[] args) {
		String n="mom";
		String temp=n;
		String rev="";
		for(int i=n.length()-1;i>=0;i--) {
			rev=rev+n.charAt(i);
		}
		if(rev.equals(temp)) {
			System.out.println(temp+" is palindrome");
		}else {
			System.out.println(temp+" is not palindrome");
		}
	}

}
