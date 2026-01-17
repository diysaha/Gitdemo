package practice;

import java.util.*;

public class CheckVowel {

	public static void main(String[] args) {
		
String input = "hello world";
        
        if (containsVowel(input)) {
            System.out.println("The string contains vowels.");
        } else {
            System.out.println("The string does not contain vowels.");
        }
    }

    public static boolean containsVowel(String input) {
        // Convert the string to lowercase to simplify the check
        input = input.toLowerCase();
        
        // Check each character in the string
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return true;  // Return true if any vowel is found
            }
        }
        return false;  // Return false if no vowels are found
	}
}