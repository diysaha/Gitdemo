package practice;

public class DuplicateInString {

	public static void main(String[] args) {
		String input="helllo";
		int[]charCount=new int[200];
		for(int i=0;i<input.length();i++) {
			charCount[input.charAt(i)]++;
		}
		for(int i=0;i<charCount.length;i++) {
			if(charCount[i]>1) {
			
		System.out.println("duplicates characters:"+charCount[i]);
			}
	}

}
}