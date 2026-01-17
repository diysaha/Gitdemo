package practice;
import java.util.*;


public class PrintNum {

    public static void main(String[] args) {
    	printNumbers(1);
    }
    public static void printNumbers(int n) {
    	if(n<=100) {
    		System.out.println(n);
    		printNumbers(n+1);
    	}
    }
}
