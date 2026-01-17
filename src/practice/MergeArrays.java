package practice;

public class MergeArrays {

	public static void main(String[] args) {
		int[] array1 = {6, 8, 9, 5, 4, 3};
        String[] array2 = {"k", "l", "p", "r", "i"};

        // Calculate the length of the merged array
        int mergedLength = array1.length + array2.length;
        Object[] mergedArray = new Object[mergedLength];

        // Copy elements from the first array
        for (int i = 0; i < array1.length; i++) {
            mergedArray[i] = array1[i];
        }

        // Copy elements from the second array
        for (int i = 0; i < array2.length; i++) {
            mergedArray[array1.length + i] = array2[i];
        }

        // Print the merged array
        System.out.println("Merged array:");
        for (Object element : mergedArray) {
            System.out.print(element+" ");
        }
	}

}
