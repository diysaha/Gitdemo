package practice;

public class CapitalieFirstLetterInWord {

	public static void main(String[] args) {
		String a="im mounika how are you";
		String[] words=a.split("\\s+");
		StringBuilder capital=new StringBuilder();
		for(String word:words) {
			String firstletter=word.substring(0,1).toUpperCase();
			String restletters=word.substring(1).toLowerCase();
			capital.append(firstletter).append(restletters).append(" ");
		}
		System.out.println(capital);
	}

}
