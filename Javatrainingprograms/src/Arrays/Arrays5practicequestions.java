package Arrays;
import java.util.Arrays;
public class Arrays5practicequestions {

	public static void main(String[] args) {
//Sum of colunm		
//    int[][] arr = {{10,20,30},{40,50,60},{70,80,90}
//	};
//    for(int i=0;i<arr.length;i++) {
//    	int sum=0;
//    	for(int j=0;j<arr[i].length;j++) {
//    		sum=sum+arr[i][j];
//    	}
//    	System.out.println("Column" +(i + 1) + " sum:"+ sum);
//    }

//sum of primary diagonal elements
//		int[][] arr = {{1,2,3},{4,5,6},{7,8,9}
//		};
//		int sum =0;
//		for(int i=0;i<arr.length;i++) {
//			sum =sum + arr[i][i];
//		
//	}
//		System.out.println("Sum of primary diagonal elements is "+sum);
		
// Count even and odd elements
//		int [][] arr = {{10,15,20},{25,30,35},{40,45,50}
//				};
//		int evencount =0;
//		int oddcount=0;
//		
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				if(arr[i][j]%2==0) {
//					evencount++;
//				}else {
//					oddcount++;
//				}
//}
//}
//		System.out.println("Total even numbers is:"+evencount);
//		System.out.println("Total odd numbers is:"+oddcount);
		
//Transpose of a matrix
		int[][] arr = {{1,2,3},{4,5,6}
		};
		for(int i=0;i<arr[0].length;i++) {
			for(int j=0;j<arr.length;j++) {
				System.out.print(arr[j][i]+ " ");
		
		}	
		System.out.println();
		
//Largest element in each row	
//		int[][] arr = {{10,25,30},{45,20,15},{12,80,35}
//	};
//		for(int i = 0;i<arr.length;i++) 
//		{
//			int big=arr[i][0];
//			for(int j =0;j<arr[i].length;j++)
//			{
//				if(arr[i][j]>big) {
//			big=arr[i][j];
//			}
//			
//		}
//		System.out.println("row" +(i + 1)+ "biggest:"+big);
//		
//}
}
}
}