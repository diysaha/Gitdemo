package practice;

import java.util.HashSet;
import java.util.Set;

public class ArrayDuplicates {

	public static void main(String[] args) {
		int[] array = {1, 2, 3, 4, 5,9,9, 1, 2, 6};

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int number : array) {
            if (!seen.add(number)) {
                duplicates.add(number);
            }
        }

        System.out.println( duplicates);

	}

}
