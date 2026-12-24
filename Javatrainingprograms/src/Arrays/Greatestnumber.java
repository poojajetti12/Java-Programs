package Arrays;
import java.util.Scanner;
public class Greatestnumber {

	public static void main(String[] args) {
//		greatest  of all numbers
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter the size:");
			int n = sc.nextInt();
				System.out.print("enter the elements");
				int[] arr= new int[n];
				int high=arr[0];
				for(int i=0;i<arr.length;i++) {
					arr[i]=sc.nextInt();
					if(arr[i]>high) {
						high=arr[i];
					}
					
			}System.out.print(high);
	}

}
