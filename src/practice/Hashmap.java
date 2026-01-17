package practice;
import java.util.*;

public class Hashmap {

	public static void main(String[] args) {
		HashMap<Integer,Integer> map=new HashMap<>();
		map.put(1, 2);
		map.put(2, 8);
		map.put(3, 9);
		HashMap<Integer,Integer> map1=new HashMap<>();
		for(HashMap.Entry<Integer,Integer>entry:map.entrySet()) {
			Integer keys=entry.getKey();
			Integer values=entry.getValue();
			map1.put(keys,values*2);
			
		}
		System.out.println(map1);
	}

}
