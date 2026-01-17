package practice;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicates {

	public static void main(String[] args) {
		int[]a= {9,9,8,5,7,6,5,4,5,4,6,8};
		Set<Integer>set=new HashSet<>();
		for(int n:a) {
			set.add(n);
		}
		System.out.println(set);
	}

}
 /*for string
String[]a={"m","o","m","o","n","p"};
Set<String>set=new HashSet<>();
	for(String c:a){
	set.add(c);
}
System.out.println(set);*/
	