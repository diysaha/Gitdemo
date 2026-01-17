package practice;

public class PrintVowels {

	public static void main(String[] args) {
		String a="Im mounika";
		
		for(int i=0;i<a.length();i++) {
			char ch=Character.toLowerCase(a.charAt(i));
		
		if(ch=='a'||ch=='i'||ch=='e'||ch=='o'||ch=='u') {
			System.out.println(ch);
		}

	}
		
	}
}
//print position of vowels
/*String a="Im mounika";
for(int i=0;i<a.length();i++) {
	char ch=Character.toLowerCase(a.charAt(i));
	
	if(ch=='a'||ch=='i'||ch=='e'||ch=='o'||ch=='u') {
		System.out.println(ch+":"+(i+1));
	}
	
}}
}*/