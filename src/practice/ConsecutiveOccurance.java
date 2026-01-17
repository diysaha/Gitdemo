package practice;

public class ConsecutiveOccurance {

	public static void main(String[] args) {
		int[] n= {1,1,2,3,4,5,9,80,7};
		int count=0;
		int max=0;
		for(int i=0;i<n.length-1;i++) {
			if(n[i]+1==n[i+1]) {
				count++;
			}else {
				count=0;
			}
			max=Math.max(max, count+1);
		}
		System.out.println(max);
	}

}
