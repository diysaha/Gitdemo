package practice;

import java.util.*;
import java.util.Map.Entry;

public class CountOfChar{
    public static void main(String[] args){
        String input ="ZIMTMMIIMMMTTTTTAAAMMMM";
        HashMap<Character, Integer> charCountMap = new HashMap<>();
        
        for(int i=0; i<input.length(); i++){
            char currentChar= input.charAt(i);
            
                if(charCountMap.containsKey(currentChar)){
                    charCountMap.put(currentChar, charCountMap.get(currentChar) +1);
                }else{
                    charCountMap.put(currentChar, 1);
                }
            }
      
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            
                System.out.println(entry.getKey() + ": " + entry.getValue() + " times");
            
            
        }

    }
}
//for words in a string
/*String input = "welcome to capgemini";
HashMap<Character, Integer> charCountMap = new HashMap<>();


String normalizedInput = input.replaceAll("\\s+", "").toLowerCase();


for (char c : normalizedInput.toCharArray()) {
    if (charCountMap.containsKey(c)) {
        charCountMap.put(c, charCountMap.get(c) + 1);
    } else {
        charCountMap.put(c, 1);
    }
}
for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {

System.out.println(entry.getKey() + ": " + entry.getValue() + " times");


}}}*/

// for words count in string 
/*String s = "Test Java Test";
HashMap<String, Integer> map = new HashMap<>();

// Split the string into words
String[] words = s.split("\\s+");


for (String word : words) {
    if (map.containsKey(word)) {
        map.put(word, map.get(word) + 1);
    } else {
        map.put(word, 1);
    }
}


for (Map.Entry<String, Integer> entry : map.entrySet()) {

System.out.println(entry.getKey() + ": " + entry.getValue() + " times");

}
}
}*/