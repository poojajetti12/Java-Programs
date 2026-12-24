package Arrays;

public class Duplicate {

	public static void main(String[] args) {
	//write a java program to display give elements from given array(duplicate)
		int[] arr= {3,6,1,2,3,9,4,4,7,6,10};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length-1;j++) {
		if(arr[i]==arr[j]) {
				System.out.print(arr[i]+" ");
			}
		}
		}
	}
}
